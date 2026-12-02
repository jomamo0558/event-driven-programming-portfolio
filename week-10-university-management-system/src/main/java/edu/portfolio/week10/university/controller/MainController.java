package edu.portfolio.week10.university.controller;

import edu.portfolio.week10.university.dao.UniversityDao;
import edu.portfolio.week10.university.model.*;
import edu.portfolio.week10.university.service.BoundedEventQueue;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Routes UI action events, starts background work and publishes results on the FX thread. */
public final class MainController {
    @FXML private VBox dashboardPane, studentsPane, eventQueuePane;
    @FXML private Label dashboardCount, dashboardHeartbeat, globalStatus, queueStatus;
    @FXML private TextArea eventQueueLog;
    @FXML private TextField registrationField, firstNameField, lastNameField, emailField;
    @FXML private ComboBox<Program> programChoice;
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student,String> registrationColumn, firstNameColumn, lastNameColumn, emailColumn, programColumn;
    @FXML private Button saveButton, produceButton;

    private UniversityDao dao;
    private final ScheduledExecutorService scheduler=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"dashboard-heartbeat");t.setDaemon(true);return t;});
    private final BoundedEventQueue eventQueue = new BoundedEventQueue(8);
    private final ExecutorService producerExecutor = Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"event-producer");t.setDaemon(true);return t;});
    private final ExecutorService consumerExecutor = Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"event-consumer");t.setDaemon(true);return t;});
    private final AtomicInteger eventSequence = new AtomicInteger();
    private boolean loading;
    private final DateTimeFormatter clock=DateTimeFormatter.ofPattern("HH:mm:ss");

    public void setDao(UniversityDao dao){this.dao=dao;}

    @FXML private void initialize(){
        registrationColumn.setCellValueFactory(c->c.getValue().registrationNumberProperty());
        firstNameColumn.setCellValueFactory(c->c.getValue().firstNameProperty());
        lastNameColumn.setCellValueFactory(c->c.getValue().lastNameProperty());
        emailColumn.setCellValueFactory(c->c.getValue().emailProperty());
        programColumn.setCellValueFactory(c->c.getValue().programNameProperty());
        restoreBinding();
        startQueueConsumer();
        showDashboard();
    }

    private static boolean blank(String s){return s==null||s.isBlank();}
    private static boolean validEmail(String s){return s!=null&&s.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");}

    private void restoreBinding(){
        saveButton.disableProperty().bind(Bindings.createBooleanBinding(
                ()->loading||blank(registrationField.getText())||blank(firstNameField.getText())
                        ||blank(lastNameField.getText())||!validEmail(emailField.getText())
                        ||programChoice.getValue()==null,
                registrationField.textProperty(),firstNameField.textProperty(),
                lastNameField.textProperty(),emailField.textProperty(),programChoice.valueProperty()));
    }

    @FXML private void showDashboard(){
        dashboardPane.setVisible(true);dashboardPane.setManaged(true);
        studentsPane.setVisible(false);studentsPane.setManaged(false);
        eventQueuePane.setVisible(false);eventQueuePane.setManaged(false);
        refreshDashboard();
    }

    @FXML private void showStudents(){
        dashboardPane.setVisible(false);dashboardPane.setManaged(false);
        studentsPane.setVisible(true);studentsPane.setManaged(true);
        eventQueuePane.setVisible(false);eventQueuePane.setManaged(false);
        loadReferenceAndStudents();
    }

    @FXML private void showEventQueue(){
        dashboardPane.setVisible(false);dashboardPane.setManaged(false);
        studentsPane.setVisible(false);studentsPane.setManaged(false);
        eventQueuePane.setVisible(true);eventQueuePane.setManaged(true);
    }

    @FXML private void refresh(){
        refreshDashboard();
        if(studentsPane.isVisible())loadReferenceAndStudents();
    }

    private void loadReferenceAndStudents(){
        Task<Loaded> task=new Task<>(){
            protected Loaded call()throws Exception{return new Loaded(dao.findPrograms(),dao.findStudents());}
        };
        task.setOnRunning(e->status("Loading records in background…"));
        task.setOnSucceeded(e->{
            programChoice.setItems(FXCollections.observableArrayList(task.getValue().programs));
            studentTable.setItems(FXCollections.observableArrayList(task.getValue().students));
            status("Loaded "+task.getValue().students.size()+" student(s)");
        });
        task.setOnFailed(e->status("Load failed: "+message(task.getException())));
        run(task);
    }

    @FXML private void saveStudent(){
        String reg=registrationField.getText().trim(),first=firstNameField.getText().trim(),
                last=lastNameField.getText().trim(),email=emailField.getText().trim();
        Integer pid=programChoice.getValue().id();
        Task<Void> task=new Task<>(){
            protected Void call()throws Exception{dao.saveStudent(reg,first,last,email,pid);return null;}
        };
        loading=true;saveButton.disableProperty().unbind();saveButton.setDisable(true);
        task.setOnSucceeded(e->{
            loading=false;restoreBinding();registrationField.clear();firstNameField.clear();
            lastNameField.clear();emailField.clear();status("Student saved; refreshing list");
            loadReferenceAndStudents();refreshDashboard();
        });
        task.setOnFailed(e->{loading=false;restoreBinding();status("Save failed: "+message(task.getException()));});
        run(task);
    }

    private void refreshDashboard(){
        if(dao==null)return;
        Task<Integer> task=new Task<>(){
            protected Integer call()throws Exception{return dao.countStudents();}
        };
        task.setOnSucceeded(e->dashboardCount.setText("Enrolled students: "+task.getValue()));
        task.setOnFailed(e->dashboardCount.setText("Student count unavailable — "+message(task.getException())));
        run(task);
    }

    /** Producer puts work items into a bounded queue; consumer takes them on another thread. */
    private void startQueueConsumer(){
        consumerExecutor.execute(()->{
            try{
                while(!Thread.currentThread().isInterrupted()){
                    String event=eventQueue.consume();
                    Platform.runLater(()->{
                        eventQueueLog.appendText("Consumed: "+event+System.lineSeparator());
                        queueStatus.setText("Queue size: "+eventQueue.size()+" | Consumer processed an event");
                    });
                }
            }catch(InterruptedException ex){Thread.currentThread().interrupt();}
        });
    }

    @FXML private void produceEvents(){
        produceButton.setDisable(true);
        producerExecutor.execute(()->{
            try{
                for(int i=0;i<5;i++){
                    String event="Event #"+eventSequence.incrementAndGet()
                            +" produced at "+LocalTime.now().format(clock);
                    eventQueue.publish(event);
                    Platform.runLater(()->queueStatus.setText(
                            "Queue size: "+eventQueue.size()+" | Producer submitted work"));
                    Thread.sleep(250);
                }
                Platform.runLater(()->{
                    eventQueueLog.appendText("Producer batch completed."+System.lineSeparator());
                    produceButton.setDisable(false);
                });
            }catch(InterruptedException ex){
                Thread.currentThread().interrupt();
                Platform.runLater(()->produceButton.setDisable(false));
            }
        });
    }

    public void startHeartbeat(){
        scheduler.scheduleAtFixedRate(()->{
            String time=LocalTime.now().format(clock);
            Platform.runLater(()->dashboardHeartbeat.setText("Dashboard heartbeat · "+time+" (every 5 seconds)"));
        },0,5,TimeUnit.SECONDS);
        refreshDashboard();
    }

    public void shutdown(){
        scheduler.shutdownNow();
        producerExecutor.shutdownNow();
        consumerExecutor.shutdownNow();
    }

    private void run(Task<?> task){Thread t=new Thread(task,"university-database-task");t.setDaemon(true);t.start();}
    private void status(String value){globalStatus.setText(value);}
    private static String message(Throwable t){return t==null?"Unknown error":(t.getMessage()==null?t.getClass().getSimpleName():t.getMessage());}
    private record Loaded(java.util.List<Program> programs,java.util.List<Student> students){}
}
