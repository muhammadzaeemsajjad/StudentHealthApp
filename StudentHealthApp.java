import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class StudentHealthApp extends JFrame {

    private JTextField tfStudentID, tfName, tfAge;
    private JRadioButton rbMale, rbFemale;
    private JComboBox<String> cbBloodGroup;
    private JTextArea taConditions;
    private DefaultListModel<String> listModel;
    private JList<String> recordsList;

    private static final String DATA_FILE = "records.dat";
    private ArrayList<StudentHealthRecord> records = new ArrayList<>();

    public StudentHealthApp() {
        setTitle("Student Health Records Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== LIGHT THEME COLORS =====
        Color bgLight = new Color(245, 245, 245);
        Color panelLight = new Color(255, 255, 255);
        Color borderGrey = new Color(180, 180, 180);
        Color labelColor = new Color(50, 50, 50);

        getContentPane().setBackground(bgLight);

        // ===== FONT SETTINGS =====
        Font labelFont = new Font("Times New Roman", Font.BOLD, 14);
        Font fieldFont = new Font("Times New Roman", Font.BOLD, 14);
        Font buttonFont = new Font("Times New Roman", Font.BOLD, 14);
        Font listFont = new Font("Times New Roman", Font.BOLD, 14);

        // ===== TITLE PANEL =====
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(60, 179, 113));
        JLabel titleLabel = new JLabel("Student Health Records Management System");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 22));
        titlePanel.add(titleLabel);
        titlePanel.setBorder(new EmptyBorder(12, 10, 12, 10));
        add(titlePanel, BorderLayout.NORTH);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(bgLight);
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(panelLight);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderGrey, 1),
                new EmptyBorder(15, 15, 15, 15)
        ));

        // ---- FIELDS ----
        formPanel.add(createFieldPanel("Student ID:", tfStudentID = new JTextField(), labelFont, fieldFont, panelLight, labelColor));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFieldPanel("Name:", tfName = new JTextField(), labelFont, fieldFont, panelLight, labelColor));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFieldPanel("Age:", tfAge = new JTextField(), labelFont, fieldFont, panelLight, labelColor));
        formPanel.add(Box.createVerticalStrut(12));

        // ---- GENDER ----
        JPanel pGender = new JPanel();
        pGender.setLayout(new BoxLayout(pGender, BoxLayout.X_AXIS));
        pGender.setBackground(panelLight);
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setPreferredSize(new Dimension(100, 30));
        lblGender.setForeground(labelColor);
        lblGender.setFont(labelFont);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbMale.setBackground(panelLight);
        rbFemale.setBackground(panelLight);
        rbMale.setForeground(labelColor);
        rbFemale.setForeground(labelColor);
        rbMale.setFont(fieldFont);
        rbFemale.setFont(fieldFont);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        pGender.add(lblGender);
        pGender.add(rbMale);
        pGender.add(rbFemale);
        formPanel.add(pGender);
        formPanel.add(Box.createVerticalStrut(12));

        // ---- BLOOD GROUP ----
        JPanel pBlood = new JPanel();
        pBlood.setLayout(new BoxLayout(pBlood, BoxLayout.X_AXIS));
        pBlood.setBackground(panelLight);

        JLabel lblBlood = new JLabel("Blood Group:");
        lblBlood.setPreferredSize(new Dimension(100, 30));
        lblBlood.setForeground(labelColor);
        lblBlood.setFont(labelFont);

        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        cbBloodGroup = new JComboBox<>(bloodGroups);
        cbBloodGroup.setFont(fieldFont);

        pBlood.add(lblBlood);
        pBlood.add(cbBloodGroup);
        formPanel.add(pBlood);
        formPanel.add(Box.createVerticalStrut(12));

        // ---- CONDITIONS ----
        JLabel lblConditions = new JLabel("Existing Conditions / Notes:");
        lblConditions.setForeground(labelColor);
        lblConditions.setFont(labelFont);
        lblConditions.setAlignmentX(Component.LEFT_ALIGNMENT);

        taConditions = new JTextArea(6, 25);
        taConditions.setLineWrap(true);
        taConditions.setWrapStyleWord(true);
        taConditions.setFont(fieldFont);
        taConditions.setBorder(BorderFactory.createLineBorder(borderGrey));

        JScrollPane spConditions = new JScrollPane(taConditions);
        formPanel.add(lblConditions);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(spConditions);

        // ===== LEFT LIST PANEL =====
        JPanel listPanel = new JPanel(new BorderLayout(10, 10));
        listPanel.setBackground(panelLight);
        listPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderGrey, 1),
                new EmptyBorder(10, 10, 10, 10)
        ));

        listModel = new DefaultListModel<>();
        recordsList = new JList<>(listModel);
        recordsList.setFont(listFont);

        JScrollPane spList = new JScrollPane(recordsList);
        listPanel.add(spList, BorderLayout.CENTER);
        listPanel.setPreferredSize(new Dimension(260, 600));

        // ===== RIGHT BUTTON PANEL =====
        JPanel rightButtons = new JPanel();
        rightButtons.setLayout(new BoxLayout(rightButtons, BoxLayout.Y_AXIS));
        rightButtons.setBackground(panelLight);
        rightButtons.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton btnAdd = createStyledButton("Add / Save", new Color(0, 191, 255), buttonFont);
        JButton btnViewAll = createStyledButton("View All", new Color(0, 191, 255), buttonFont);
        JButton btnSearch = createStyledButton("Search", new Color(0, 191, 255), buttonFont);
        JButton btnClear = createStyledButton("Clear Form", new Color(0, 191, 255), buttonFont);
        JButton btnDelete = createStyledButton("Delete", new Color(200, 50, 50), buttonFont);

        for (JButton b : new JButton[]{btnAdd, btnViewAll, btnSearch, btnClear, btnDelete}) {
            b.setMaximumSize(new Dimension(160, 40));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            rightButtons.add(b);
            rightButtons.add(Box.createRigidArea(new Dimension(0, 12)));
        }

        // ===== ADD PANELS TO MAIN =====
        mainPanel.add(listPanel, BorderLayout.WEST);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(rightButtons, BorderLayout.EAST);

        add(mainPanel, BorderLayout.CENTER);

        // ===== LOAD RECORDS =====
        loadRecordsFromFile();
        refreshListModel();

        // ===== ACTION LISTENERS =====
        btnAdd.addActionListener(e -> addOrUpdateRecord());
        btnViewAll.addActionListener(e -> {
    loadRecordsFromFile();
    showAllRecordsInTable();
});

        btnSearch.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Enter Student ID:");
            if (id != null) {
                StudentHealthRecord r = findById(id.trim());
                if (r != null) populateForm(r);
                else JOptionPane.showMessageDialog(this, "Record not found.");
            }
        });
        btnClear.addActionListener(e -> clearForm());
        btnDelete.addActionListener(e -> deleteSelectedRecord());
    }

    private JPanel createFieldPanel(String label, JTextField field, Font labelFont, Font fieldFont, Color bg, Color fg) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.X_AXIS));
        p.setBackground(bg);

        JLabel lbl = new JLabel(label);
        lbl.setForeground(fg);
        lbl.setFont(labelFont);
        lbl.setPreferredSize(new Dimension(100, 30));

        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);
        field.setFont(fieldFont);

        p.add(lbl);
        p.add(field);

        return p;
    }

    private JButton createStyledButton(String text, Color bgColor, Font font) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ===== FORM LOGIC & FILE HANDLING =====
    private void populateForm(StudentHealthRecord r) {
        tfStudentID.setText(r.getStudentId());
        tfName.setText(r.getName());
        tfAge.setText(String.valueOf(r.getAge()));
        rbMale.setSelected("Male".equalsIgnoreCase(r.getGender()));
        rbFemale.setSelected("Female".equalsIgnoreCase(r.getGender()));
        cbBloodGroup.setSelectedItem(r.getBloodGroup());
        taConditions.setText(r.getExistingConditions());
    }

    private void clearForm() {
        tfStudentID.setText("");
        tfName.setText("");
        tfAge.setText("");
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
        cbBloodGroup.setSelectedIndex(-1);
        taConditions.setText("");
        recordsList.clearSelection();
    }

    private void addOrUpdateRecord() {
        String id = tfStudentID.getText().trim();
        String name = tfName.getText().trim();
        String ageStr = tfAge.getText().trim();
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "";
        String blood = (cbBloodGroup.getSelectedIndex() >= 0) ? (String) cbBloodGroup.getSelectedItem() : "";
        String conditions = taConditions.getText().trim();

        if (id.isEmpty() || name.isEmpty() || ageStr.isEmpty() || gender.isEmpty() || blood.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int age;
        try { age = Integer.parseInt(ageStr); if(age <= 0) throw new NumberFormatException(); }
        catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid Age.", "Error", JOptionPane.ERROR_MESSAGE); return; }

        StudentHealthRecord existing = findById(id);
        if(existing != null){
            int resp = JOptionPane.showConfirmDialog(this, "Record exists. Update?", "Confirm", JOptionPane.YES_NO_OPTION);
            if(resp != JOptionPane.YES_OPTION) return;
            existing.setName(name); existing.setAge(age); existing.setGender(gender); existing.setBloodGroup(blood); existing.setExistingConditions(conditions);
        } else { records.add(new StudentHealthRecord(id,name,age,gender,blood,conditions)); }

        try{ saveRecordsToFile(); refreshListModel(); JOptionPane.showMessageDialog(this,"Saved successfully."); }
        catch(IOException ioe){ JOptionPane.showMessageDialog(this,"Error saving.","I/O Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void deleteSelectedRecord() {
        String sel = recordsList.getSelectedValue();
        if(sel == null){ JOptionPane.showMessageDialog(this,"Select a record first."); return; }
        String id = sel.split(" - ")[0];
        StudentHealthRecord rec = findById(id);
        int resp = JOptionPane.showConfirmDialog(this,"Delete record?","Confirm",JOptionPane.YES_NO_OPTION);
        if(resp != JOptionPane.YES_OPTION) return;
        records.remove(rec);
        try{ saveRecordsToFile(); refreshListModel(); clearForm(); }
        catch(IOException e){ JOptionPane.showMessageDialog(this,"Error deleting.","I/O Error",JOptionPane.ERROR_MESSAGE); }
    }
    private void showAllRecordsInTable() {

    if (records.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No records available.");
        return;
    }

    // Column names
    String[] columns = {
            "Student ID", "Name", "Age", "Gender", "Blood Group", "Conditions"
    };

    // Table data
    Object[][] data = new Object[records.size()][6];
    for (int i = 0; i < records.size(); i++) {
        StudentHealthRecord r = records.get(i);
        data[i][0] = r.getStudentId();
        data[i][1] = r.getName();
        data[i][2] = r.getAge();
        data[i][3] = r.getGender();
        data[i][4] = r.getBloodGroup();
        data[i][5] = r.getExistingConditions();
    }

    JTable table = new JTable(data, columns);
    table.setFont(new Font("Times New Roman", Font.PLAIN, 14));
    table.setRowHeight(24);
    table.getTableHeader().setFont(new Font("Times New Roman", Font.BOLD, 14));

    JScrollPane scrollPane = new JScrollPane(table);

    JDialog dialog = new JDialog(this, "All Student Health Records", true);
    dialog.setSize(900, 400);
    dialog.setLocationRelativeTo(this);
    dialog.add(scrollPane);
    dialog.setVisible(true);
}


    private StudentHealthRecord findById(String id) { for(StudentHealthRecord r:records){ if(r.getStudentId().equalsIgnoreCase(id)) return r; } return null; }
    private void refreshListModel(){ listModel.clear(); for(StudentHealthRecord r:records) listModel.addElement(r.getStudentId()+" - "+r.getName()); }
    @SuppressWarnings("unchecked")
    private void loadRecordsFromFile(){ try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(DATA_FILE))){ records = (ArrayList<StudentHealthRecord>)ois.readObject(); } catch(Exception e){ records = new ArrayList<>(); } }
    private void saveRecordsToFile() throws IOException{ try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(DATA_FILE))){ oos.writeObject(records); } }

    public static void main(String[] args){ SwingUtilities.invokeLater(() -> new StudentHealthApp().setVisible(true)); }
}

class StudentHealthRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    private String studentId,name,gender,bloodGroup,existingConditions;
    private int age;
    public StudentHealthRecord(String studentId,String name,int age,String gender,String bloodGroup,String existingConditions){ this.studentId=studentId; this.name=name; this.age=age; this.gender=gender; this.bloodGroup=bloodGroup; this.existingConditions=existingConditions; }
    public String getStudentId(){return studentId;} public String getName(){return name;} public int getAge(){return age;} public String getGender(){return gender;} public String getBloodGroup(){return bloodGroup;} public String getExistingConditions(){return existingConditions;}
    public void setName(String name){this.name=name;} public void setAge(int age){this.age=age;} public void setGender(String gender){this.gender=gender;} public void setBloodGroup(String bloodGroup){this.bloodGroup=bloodGroup;} public void setExistingConditions(String existingConditions){this.existingConditions=existingConditions;}
}
