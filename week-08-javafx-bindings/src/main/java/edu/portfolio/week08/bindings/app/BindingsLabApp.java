package edu.portfolio.week08.bindings.app;

import edu.portfolio.week08.bindings.model.Person;
import edu.portfolio.week08.bindings.model.RegistrationFormModel;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

/** Interactive demonstrations for the Week 8 properties-and-bindings outcomes. */
public final class BindingsLabApp extends Application {
    @Override public void start(Stage stage) {
        TabPane tabs = new TabPane(tab("Model & listeners", listenerDemo()),
                tab("Bindings", bindingDemo()), tab("Reactive form", registrationForm()));
        stage.setTitle("Week 8 — JavaFX Properties and Bindings");
        stage.setScene(new Scene(tabs, 680, 460));
        stage.show();
    }

    private Tab tab(String title, javafx.scene.Node content) {
        Tab tab = new Tab(title, content);
        tab.setClosable(false);
        return tab;
    }

    private VBox listenerDemo() {
        Person person = new Person();
        TextField name = new TextField(); name.setPromptText("Enter a name");
        TextField age = new TextField("0"); age.setPrefColumnCount(8);
        Label greeting = new Label();
        greeting.textProperty().bind(Bindings.concat("Person: ", person.nameProperty(), " (age ", person.ageProperty(), ")"));
        TextArea log = new TextArea("Change name/age; listeners report below.\n");
        log.setWrapText(true);
        log.setEditable(false);
        log.setPrefRowCount(5);
        person.nameProperty().addListener((javafx.beans.InvalidationListener) observable ->
                log.appendText("InvalidationListener: name property became invalid.\n"));
        person.nameProperty().addListener((observable, oldValue, newValue) ->
                log.appendText("ChangeListener: name changed from ‘" + oldValue + "’ to ‘" + newValue + "’.\n"));
        name.textProperty().addListener((observable, oldValue, newValue) -> person.setName(newValue));
        age.textProperty().addListener((observable, oldValue, newValue) -> {
            try { if (!newValue.isBlank()) person.setAge(Integer.parseInt(newValue)); }
            catch (IllegalArgumentException ex) { age.setStyle("-fx-border-color: firebrick;"); return; }
            age.setStyle("");
        });
        VBox box = new VBox(12, new Label("Observable Person model — edit either field"), name,
                new Label("Age (non-negative integer)"), age, greeting, log);
        box.setPadding(new Insets(20)); return box;
    }

    private VBox bindingDemo() {
        TextField source = new TextField(); source.setPromptText("Type to update one-way label");
        Label oneWay = new Label("The label follows the text field.");
        oneWay.textProperty().bind(source.textProperty().concat(" — observed"));
        Slider slider = new Slider(0, 100, 50); slider.setShowTickMarks(true); slider.setShowTickLabels(true);
        TextField number = new TextField("50"); number.setPrefColumnCount(8);
        number.textProperty().bindBidirectional(slider.valueProperty(), new NumberStringConverter());
        VBox box = new VBox(14, new Label("Unidirectional: source field → bound label"), source, oneWay,
                new Separator(), new Label("Bidirectional: slider ↔ text field (NumberStringConverter)"), slider, number);
        box.setPadding(new Insets(20)); return box;
    }

    private GridPane registrationForm() {
        RegistrationFormModel model = new RegistrationFormModel();
        TextField name = new TextField(), email = new TextField();
        TextArea bio = new TextArea(); bio.setPrefRowCount(4); bio.setWrapText(true);
        name.textProperty().bindBidirectional(model.nameProperty());
        email.textProperty().bindBidirectional(model.emailProperty());
        bio.textProperty().bindBidirectional(model.bioProperty());
        Label count = new Label(); count.textProperty().bind(model.characterCountBinding());
        Label preview = new Label(); preview.setWrapText(true); preview.textProperty().bind(model.previewBinding());
        Label status = new Label("Complete a nonblank name, email containing @, and bio up to 150 characters.");
        Button submit = new Button("Submit registration"); submit.disableProperty().bind(model.validBinding().not());
        submit.setOnAction(event -> status.setText("Ready to submit for " + model.nameProperty().get() + " (demo only)."));
        GridPane grid = new GridPane(); grid.setPadding(new Insets(20)); grid.setHgap(12); grid.setVgap(12);
        grid.addRow(0, new Label("Name:"), name); grid.addRow(1, new Label("Email:"), email);
        grid.addRow(2, new Label("Bio:"), bio); grid.add(count, 1, 3); grid.add(preview, 1, 4);
        grid.add(submit, 1, 5); grid.add(status, 1, 6); return grid;
    }

    public static void main(String[] args) { launch(args); }
}
