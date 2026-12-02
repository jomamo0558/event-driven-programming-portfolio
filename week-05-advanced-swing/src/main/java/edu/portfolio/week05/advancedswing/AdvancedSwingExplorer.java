package edu.portfolio.week05.advancedswing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.JTree;

/** Week 5 portfolio app: a safe, deterministic, in-memory file-browser teaching demo. */
public final class AdvancedSwingExplorer {
    private final DefaultTableModel filesModel = new DefaultTableModel(new Object[]{"Name", "Kind", "Size", "Modified"}, 0) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };
    private final DefaultTableModel studentsModel = new DefaultTableModel(new Object[]{"ID", "Name", "Age", "Grade", "GPA"}, 0) {
        @Override public boolean isCellEditable(int row, int col) { return col == 1 || col == 3; }
        @Override public Class<?> getColumnClass(int col) { return switch (col) { case 0,2 -> Integer.class; case 4 -> Double.class; default -> String.class; }; }
    };
    private final JLabel location = new JLabel("/Home");
    private final JLabel status = new JLabel("Synthetic sample workspace · ready");
    private final JTextArea preview = new JTextArea();
    private final JTree tree = new JTree();
    private final JTable filesTable = new JTable(filesModel);
    private final JFrame frame = new JFrame("Week 5 — Advanced Swing Explorer");
    private String currentPath = "/Home";

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new AdvancedSwingExplorer().show()); }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(900, 570));
        frame.setSize(1120, 720);
        frame.setLocationByPlatform(true);
        frame.setJMenuBar(createMenu());
        frame.add(createToolbar(), BorderLayout.NORTH);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Explorer", createExplorerPane());
        tabs.addTab("Student records", createStudentsPane());
        tabs.addTab("Contacts", createContactsPane());
        tabs.addTab("Settings & notes", createSettingsPane());
        frame.add(tabs, BorderLayout.CENTER);
        status.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        frame.add(status, BorderLayout.SOUTH);
        loadFolder(currentPath);
        frame.setVisible(true);
    }

    private JMenuBar createMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem open = new JMenuItem("Open sample text…"); open.addActionListener(e -> openSample());
        JMenuItem save = new JMenuItem("Save notes as…"); save.addActionListener(e -> saveNotes());
        JMenuItem refresh = new JMenuItem("Refresh view"); refresh.addActionListener(e -> loadFolder(currentPath));
        JMenuItem exit = new JMenuItem("Exit"); exit.addActionListener(e -> { if (JOptionPane.showConfirmDialog(frame,"Close the sample explorer?","Confirm exit",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) frame.dispose(); });
        file.add(open); file.add(save); file.add(refresh); file.addSeparator(); file.add(exit);
        JMenu view = new JMenu("View"); JMenuItem home = new JMenuItem("Home"); home.addActionListener(e -> loadFolder("/Home"));
        JMenuItem up = new JMenuItem("Up one folder"); up.addActionListener(e -> loadFolder(ExplorerData.parent(currentPath)));
        view.add(home); view.add(up);
        JMenu help = new JMenu("Help"); JMenuItem about = new JMenuItem("About"); about.addActionListener(e -> JOptionPane.showMessageDialog(frame,"Advanced Swing components: JList, JTable, JTree, tabs, renderers, menus and dialogs.\nAll displayed records are synthetic.","About",JOptionPane.INFORMATION_MESSAGE)); help.add(about);
        bar.add(file); bar.add(view); bar.add(help); return bar;
    }

    private JToolBar createToolbar() {
        JToolBar toolbar = new JToolBar(); toolbar.setFloatable(false);
        JButton home = new JButton("Home"); home.addActionListener(e -> loadFolder("/Home"));
        JButton up = new JButton("Up"); up.addActionListener(e -> loadFolder(ExplorerData.parent(currentPath)));
        JButton refresh = new JButton("Refresh"); refresh.addActionListener(e -> loadFolder(currentPath));
        toolbar.add(home); toolbar.add(up); toolbar.add(refresh); toolbar.addSeparator(); toolbar.add(new JLabel(" Location: ")); toolbar.add(location);
        return toolbar;
    }

    private JSplitPane createExplorerPane() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Home");
        DefaultMutableTreeNode docs = new DefaultMutableTreeNode("Documents"); docs.add(new DefaultMutableTreeNode("Readme.txt")); docs.add(new DefaultMutableTreeNode("Schedule.csv")); docs.add(new DefaultMutableTreeNode("Report.pdf"));
        DefaultMutableTreeNode pictures = new DefaultMutableTreeNode("Pictures"); pictures.add(new DefaultMutableTreeNode("Vacation.jpg"));
        DefaultMutableTreeNode projects = new DefaultMutableTreeNode("Projects"); projects.add(new DefaultMutableTreeNode("Main.java")); projects.add(new DefaultMutableTreeNode("Utils.java"));
        root.add(docs); root.add(pictures); root.add(projects); tree.setModel(new DefaultTreeModel(root)); tree.setRootVisible(true); tree.setShowsRootHandles(true);
        tree.addTreeSelectionListener(e -> { Object selected=tree.getLastSelectedPathComponent(); if (selected instanceof DefaultMutableTreeNode node && node.isLeaf()==false) { String name=String.valueOf(node.getUserObject()); loadFolder(name.equals("Home")?"/Home":"/Home/"+name); } else if (selected instanceof DefaultMutableTreeNode node) showPreview(String.valueOf(node.getUserObject())); });
        filesTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION); filesTable.setFillsViewportHeight(true); filesTable.setRowHeight(25);
        filesTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer(){ @Override public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){ Component x=super.getTableCellRendererComponent(t,v,s,f,r,c); if(!s)x.setForeground("Folder".equals(t.getValueAt(r,1))?new Color(36,92,150):Color.DARK_GRAY); return x; }});
        filesTable.addMouseListener(new MouseAdapter(){ @Override public void mouseClicked(MouseEvent e){ if(e.getClickCount()==2) activateSelectedFile(); }});
        JPopupMenu popup=new JPopupMenu(); JMenuItem open=new JMenuItem("Open / enter"); open.addActionListener(e -> activateSelectedFile()); JMenuItem inspect=new JMenuItem("Show details"); inspect.addActionListener(e -> showSelectedDetails()); popup.add(open); popup.add(inspect); filesTable.setComponentPopupMenu(popup);
        preview.setEditable(false); preview.setLineWrap(true); preview.setWrapStyleWord(true); preview.setText("Select a sample text file or folder. No host files are accessed.");
        JPanel right=new JPanel(new BorderLayout(0,6)); right.add(new JScrollPane(filesTable),BorderLayout.CENTER); right.add(new JScrollPane(preview),BorderLayout.SOUTH);
        JScrollPane treeScroll=new JScrollPane(tree); treeScroll.setPreferredSize(new Dimension(245,400));
        return new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,treeScroll,right);
    }

    private JPanel createStudentsPane() {
        for(ExplorerData.Student s:ExplorerData.students()) studentsModel.addRow(new Object[]{s.id(),s.name(),s.age(),s.grade(),s.gpa()});
        JTable table=new JTable(studentsModel); table.setRowHeight(26); table.setFillsViewportHeight(true);
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer(){ @Override public Component getTableCellRendererComponent(JTable t,Object v,boolean sel,boolean focus,int row,int col){ Component c=super.getTableCellRendererComponent(t,v,sel,focus,row,col); if(!sel && v instanceof Number n)c.setForeground(n.doubleValue()<3.0?new Color(180,30,30):new Color(30,110,65)); setHorizontalAlignment(RIGHT); return c; }});
        JButton add=new JButton("Add synthetic record"); add.addActionListener(e -> addStudent());
        JButton delete=new JButton("Delete selected"); delete.addActionListener(e -> { int r=table.getSelectedRow(); if(r<0){JOptionPane.showMessageDialog(frame,"Select a record first.","No selection",JOptionPane.WARNING_MESSAGE);return;} if(JOptionPane.showConfirmDialog(frame,"Delete selected synthetic record?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) studentsModel.removeRow(table.convertRowIndexToModel(r)); });
        JPanel panel=new JPanel(new BorderLayout()); panel.add(new JScrollPane(table),BorderLayout.CENTER); JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT)); actions.add(add);actions.add(delete);panel.add(actions,BorderLayout.SOUTH); return panel;
    }

    private JPanel createContactsPane() {
        DefaultListModel<ExplorerData.Contact> model=new DefaultListModel<>(); ExplorerData.contacts().forEach(model::addElement); JList<ExplorerData.Contact> list=new JList<>(model); list.setVisibleRowCount(7); list.setCellRenderer(new DefaultListCellRenderer(){ @Override public Component getListCellRendererComponent(JList<?> l,Object value,int index,boolean selected,boolean focus){ JLabel label=(JLabel)super.getListCellRendererComponent(l,value,index,selected,focus); if(value instanceof ExplorerData.Contact c){label.setText("●  "+c.name()+"   —   "+c.status()+"\n     "+c.detail()); if(!selected)label.setForeground(c.status().equals("Online")?new Color(25,125,75):c.status().equals("Away")?new Color(180,115,15):Color.GRAY);} label.setBorder(BorderFactory.createEmptyBorder(8,10,8,10)); return label; }});
        JTextArea info=new JTextArea("Synthetic contacts · select a row for details."); info.setEditable(false); list.addListSelectionListener(e -> {if(!e.getValueIsAdjusting()&&list.getSelectedValue()!=null){ExplorerData.Contact c=list.getSelectedValue();info.setText(c.name()+"\nStatus: "+c.status()+"\n"+c.detail());}});
        JPanel p=new JPanel(new BorderLayout()); p.add(new JScrollPane(list),BorderLayout.CENTER); p.add(new JScrollPane(info),BorderLayout.SOUTH); return p;
    }

    private JPanel createSettingsPane() {
        JTabbedPane tabs=new JTabbedPane(); JPanel general=new JPanel(new FlowLayout(FlowLayout.LEFT)); general.add(new javax.swing.JCheckBox("Show hidden sample entries")); general.add(new javax.swing.JCheckBox("Confirm file operations",true));
        JPanel appearance=new JPanel(new FlowLayout(FlowLayout.LEFT)); appearance.add(new javax.swing.JRadioButton("Light",true)); appearance.add(new javax.swing.JRadioButton("System"));
        JTextArea notes=new JTextArea("Teaching notes\n\nA renderer is a reusable paint stamp: it is called as rows are drawn. Keep it fast and restore every state it changes.\n\nTree selection updates the table model; double-click navigates.");
        tabs.addTab("General",general);tabs.addTab("Appearance",appearance);tabs.addTab("About",new JScrollPane(notes)); JPanel p=new JPanel(new BorderLayout());p.add(tabs);return p;
    }

    private void loadFolder(String path) {
        currentPath=ExplorerData.normalize(path); location.setText(currentPath); filesModel.setRowCount(0); int count=0;
        for(ExplorerData.Entry entry:ExplorerData.children(currentPath)){String size=entry.directory()?"—":formatBytes(entry.bytes());filesModel.addRow(new Object[]{entry.name(),entry.type(),size,entry.modified()});count++;}
        status.setText(count+" synthetic items · "+currentPath); preview.setText("Select a sample text file or folder. No host files are accessed.");
    }
    private void activateSelectedFile(){int r=filesTable.getSelectedRow();if(r<0)return;String name=String.valueOf(filesModel.getValueAt(filesTable.convertRowIndexToModel(r),0));String kind=String.valueOf(filesModel.getValueAt(filesTable.convertRowIndexToModel(r),1));if(kind.equals("Folder"))loadFolder(currentPath.equals("/Home")?"/Home/"+name:currentPath+"/"+name);else showPreview(name);}
    private void showPreview(String name){ for(ExplorerData.Entry e:ExplorerData.children(currentPath))if(e.name().equals(name)){preview.setText(e.preview().isBlank()?"Folder: "+name:e.preview());status.setText("Selected synthetic item: "+name);return;} preview.setText("Synthetic item selected: "+name); }
    private void showSelectedDetails(){int r=filesTable.getSelectedRow();if(r<0)return;int m=filesTable.convertRowIndexToModel(r);JOptionPane.showMessageDialog(frame,"Name: "+filesModel.getValueAt(m,0)+"\nType: "+filesModel.getValueAt(m,1)+"\nSize: "+filesModel.getValueAt(m,2)+"\nModified: "+filesModel.getValueAt(m,3),"Sample item details",JOptionPane.INFORMATION_MESSAGE);}
    private void addStudent(){String name=JOptionPane.showInputDialog(frame,"Synthetic student name:");if(name==null||name.isBlank())return;try{String ageText=JOptionPane.showInputDialog(frame,"Age:");if(ageText==null)return;int age=Integer.parseInt(ageText);String gpaText=JOptionPane.showInputDialog(frame,"GPA (0–4):");if(gpaText==null)return;double gpa=Double.parseDouble(gpaText);if(age<0||gpa<0||gpa>4)throw new IllegalArgumentException();studentsModel.addRow(new Object[]{200+studentsModel.getRowCount(),name.trim(),age,"—",gpa});}catch(IllegalArgumentException ex){JOptionPane.showMessageDialog(frame,"Enter a whole-number age and GPA from 0.0 to 4.0.","Invalid synthetic record",JOptionPane.ERROR_MESSAGE);}}
    private void openSample(){String[] choices={"Readme.txt","Schedule.csv"};String picked=(String)JOptionPane.showInputDialog(frame,"Choose an in-app sample (no disk access):","Open sample",JOptionPane.PLAIN_MESSAGE,null,choices,choices[0]);if(picked!=null){for(ExplorerData.Entry e:ExplorerData.children("/Home/Documents"))if(e.name().equals(picked)){preview.setText(e.preview());status.setText("Opened in-app sample: "+picked);}}}
    private void saveNotes(){JFileChooser chooser=new JFileChooser();chooser.setDialogTitle("Save teaching notes (explicit local choice)");if(chooser.showSaveDialog(frame)==JFileChooser.APPROVE_OPTION){Path target=chooser.getSelectedFile().toPath();if(JOptionPane.showConfirmDialog(frame,"Write notes to:\n"+target,"Confirm save",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;try{Files.writeString(target,preview.getText());status.setText("Saved notes to "+target.getFileName());}catch(IOException ex){JOptionPane.showMessageDialog(frame,"Could not save: "+ex.getMessage(),"Save error",JOptionPane.ERROR_MESSAGE);}}}
    private static String formatBytes(long bytes){if(bytes<1024)return bytes+" B";return String.format("%.1f KB",bytes/1024.0);}
}
