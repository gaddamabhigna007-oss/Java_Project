import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Stack;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AttendanceManagementSystem extends JFrame  {

    private static final long serialVersionUID = 1L;

    ArrayList<Student> students = new ArrayList<>();

    // Stores every attendance action
    Stack<AttendanceAction> attendanceHistory = new Stack<>();

    CardLayout cardLayout;
    JPanel mainPanel;

    // Registration
    JTextField rollField;
    JTextField nameField;

    JTable registrationTable;
    DefaultTableModel registrationModel;

    // Attendance
    JTable attendanceTable;
    DefaultTableModel attendanceModel;

    JToggleButton presentButton;
    JToggleButton absentButton;

    public AttendanceManagementSystem() {

        setTitle("Attendance Management System");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createHomePanel(), "HOME");
        mainPanel.add(createRegistrationPanel(), "REGISTER");
        mainPanel.add(createAttendancePanel(), "ATTENDANCE");

        add(mainPanel);

        cardLayout.show(mainPanel, "HOME");
    }

    // =========================================================
    // HOME PANEL
    // =========================================================

    private JPanel createHomePanel() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        40, 40, 40, 40
                )
        );

        JLabel title = new JLabel(
                "ATTENDANCE MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        panel.add(title, BorderLayout.NORTH);

        JPanel centerPanel =
                new JPanel(new GridLayout(2, 1, 20, 20));

        JButton registerButton =
                new JButton("Student Registration");

        JButton attendanceButton =
                new JButton("Mark Attendance");

        registerButton.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        attendanceButton.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        centerPanel.add(registerButton);
        centerPanel.add(attendanceButton);

        panel.add(centerPanel, BorderLayout.CENTER);

        registerButton.addActionListener(e ->
                cardLayout.show(mainPanel, "REGISTER")
        );

        attendanceButton.addActionListener(e -> {

            if (students.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please register students first."
                );

            } else {

                refreshAttendanceTable();

                cardLayout.show(
                        mainPanel,
                        "ATTENDANCE"
                );
            }
        });

        return panel;
    }

    // =========================================================
    // REGISTRATION PANEL
    // =========================================================

    private JPanel createRegistrationPanel() {

        JPanel panel =
                new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        JLabel heading = new JLabel(
                "STUDENT REGISTRATION",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        panel.add(heading, BorderLayout.NORTH);

        // Input panel

        JPanel inputPanel =
                new JPanel(new GridLayout(3, 2, 10, 10));

        inputPanel.add(
                new JLabel("Roll Number:")
        );

        rollField = new JTextField();

        inputPanel.add(rollField);

        inputPanel.add(
                new JLabel("Student Name:")
        );

        nameField = new JTextField();

        inputPanel.add(nameField);

        JButton registerButton =
                new JButton("Register Student");

        JButton clearButton =
                new JButton("Clear");

        inputPanel.add(registerButton);
        inputPanel.add(clearButton);

        panel.add(inputPanel, BorderLayout.CENTER);

        // Registration table

        String[] columns = {
                "Roll Number",
                "Student Name"
        };

        registrationModel =
                new DefaultTableModel(columns, 0);

        registrationTable =
                new JTable(registrationModel);

        registrationTable.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(registrationTable);

        panel.add(
                scrollPane,
                BorderLayout.SOUTH
        );

        // Navigation

        JPanel bottomPanel =
                new JPanel();

        JButton attendanceButton =
                new JButton("Go to Attendance");

        JButton homeButton =
                new JButton("Home");

        bottomPanel.add(attendanceButton);
        bottomPanel.add(homeButton);

        panel.add(
                bottomPanel,
                BorderLayout.EAST
        );

        // Register

        registerButton.addActionListener(e ->
                registerStudent()
        );

        // Clear

        clearButton.addActionListener(e -> {

            rollField.setText("");
            nameField.setText("");

        });

        // Attendance

        attendanceButton.addActionListener(e -> {

            if (students.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please register at least one student."
                );

            } else {

                refreshAttendanceTable();

                cardLayout.show(
                        mainPanel,
                        "ATTENDANCE"
                );
            }
        });

        // Home

        homeButton.addActionListener(e ->
                cardLayout.show(mainPanel, "HOME")
        );

        return panel;
    }

    // =========================================================
    // REGISTER STUDENT
    // =========================================================

    private void registerStudent() {

        String roll =
                rollField.getText().trim();

        String name =
                nameField.getText().trim();

        if (roll.isEmpty() ||
                name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Roll Number and Student Name."
            );

            return;
        }

        if (findStudent(roll) != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "This Roll Number is already registered."
            );

            return;
        }

        Student student =
                new Student(roll, name);

        students.add(student);

        refreshRegistrationTable();

        rollField.setText("");
        nameField.setText("");

        JOptionPane.showMessageDialog(
                this,
                "Student registered successfully!"
        );
    }

    // =========================================================
    // ATTENDANCE PANEL
    // =========================================================

    private JPanel createAttendancePanel() {

        JPanel panel =
                new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        JLabel heading = new JLabel(
                "MARK ATTENDANCE",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        panel.add(
                heading,
                BorderLayout.NORTH
        );

        // =====================================================
        // TOGGLE PANEL
        // =====================================================

        JPanel togglePanel =
                new JPanel();

        JLabel statusLabel =
                new JLabel("Attendance Status:");

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        presentButton =
                new JToggleButton("PRESENT");

        absentButton =
                new JToggleButton("ABSENT");

        presentButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        absentButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        // Present selected initially

        presentButton.setSelected(true);

        ButtonGroup group =
                new ButtonGroup();

        group.add(presentButton);
        group.add(absentButton);

        togglePanel.add(statusLabel);
        togglePanel.add(presentButton);
        togglePanel.add(absentButton);

        panel.add(
                togglePanel,
                BorderLayout.CENTER
        );

        // =====================================================
        // ATTENDANCE TABLE
        // =====================================================

        String[] columns = {
                "Roll Number",
                "Student Name",
                "Present",
                "Absent",
                "Attendance %"
        };

        attendanceModel =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        attendanceTable =
                new JTable(attendanceModel);

        attendanceTable.setRowHeight(35);

        attendanceTable.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        attendanceTable.getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                14
                        )
                );

        JScrollPane scrollPane =
                new JScrollPane(attendanceTable);

        panel.add(
                scrollPane,
                BorderLayout.SOUTH
        );

        // =====================================================
        // CLICK STUDENT
        // =====================================================

        attendanceTable.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e) {

                        int row =
                                attendanceTable
                                        .getSelectedRow();

                        if (row >= 0) {

                            String roll =
                                    attendanceModel
                                            .getValueAt(
                                                    row,
                                                    0
                                            )
                                            .toString();

                            markStudentAttendance(
                                    roll
                            );
                        }
                    }
                }
        );

        // =====================================================
        // BOTTOM BUTTONS
        // =====================================================

        JPanel bottomPanel =
                new JPanel();

        JButton undoButton =
                new JButton("UNDO LAST");

        JButton registrationButton =
                new JButton("Student Registration");

        JButton homeButton =
                new JButton("Home");

        undoButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        bottomPanel.add(undoButton);
        bottomPanel.add(registrationButton);
        bottomPanel.add(homeButton);

        panel.add(
                bottomPanel,
                BorderLayout.EAST
        );

        // =====================================================
        // UNDO BUTTON
        // =====================================================

        undoButton.addActionListener(e ->
                undoLastAttendance()
        );

        registrationButton.addActionListener(e ->
                cardLayout.show(
                        mainPanel,
                        "REGISTER"
                )
        );

        homeButton.addActionListener(e ->
                cardLayout.show(
                        mainPanel,
                        "HOME"
                )
        );

        return panel;
    }

    // =========================================================
    // MARK ATTENDANCE
    // =========================================================

    private void markStudentAttendance(
            String roll) {

        Student student =
                findStudent(roll);

        if (student == null) {
            return;
        }

        String status;

        if (presentButton.isSelected()) {

            student.present++;

            status = "Present";

        } else {

            student.absent++;

            status = "Absent";
        }

        // Save action in history

        AttendanceAction action =
                new AttendanceAction(
                        student,
                        status
                );

        attendanceHistory.push(action);

        refreshAttendanceTable();
    }

    // =========================================================
    // UNDO LAST ATTENDANCE
    // =========================================================

    private void undoLastAttendance() {

        if (attendanceHistory.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "There is no attendance to undo."
            );

            return;
        }

        AttendanceAction lastAction =
                attendanceHistory.pop();

        Student student =
                lastAction.student;

        if (lastAction.status.equals("Present")) {

            if (student.present > 0) {
                student.present--;
            }

        } else {

            if (student.absent > 0) {
                student.absent--;
            }
        }

        refreshAttendanceTable();

        JOptionPane.showMessageDialog(
                this,
                "Last attendance action has been undone."
        );
    }

    // =========================================================
    // FIND STUDENT
    // =========================================================

    private Student findStudent(
            String roll) {

        for (Student student : students) {

            if (student.roll.equalsIgnoreCase(
                    roll)) {

                return student;
            }
        }

        return null;
    }

    // =========================================================
    // REFRESH REGISTRATION TABLE
    // =========================================================

    private void refreshRegistrationTable() {

        registrationModel.setRowCount(0);

        for (Student student : students) {

            registrationModel.addRow(
                    new Object[]{
                            student.roll,
                            student.name
                    }
            );
        }
    }

    // =========================================================
    // REFRESH ATTENDANCE TABLE
    // =========================================================

    private void refreshAttendanceTable() {

        attendanceModel.setRowCount(0);

        for (Student student : students) {

            int total =
                    student.present +
                    student.absent;

            double percentage = 0;

            if (total > 0) {

                percentage =
                        (student.present * 100.0)
                                / total;
            }

            attendanceModel.addRow(
                    new Object[]{
                            student.roll,
                            student.name,
                            student.present,
                            student.absent,
                            String.format(
                                    "%.2f%%",
                                    percentage
                            )
                    }
            );
        }
    }

    // =========================================================
    // STUDENT CLASS
    // =========================================================

    static class Student {

        String roll;
        String name;

        int present;
        int absent;

        Student(
                String roll,
                String name) {

            this.roll = roll;
            this.name = name;

            present = 0;
            absent = 0;
        }
    }

    // =========================================================
    // ATTENDANCE ACTION CLASS
    // =========================================================

    static class AttendanceAction {

        Student student;
        String status;

        AttendanceAction(
                Student student,
                String status) {

            this.student = student;
            this.status = status;
        }
    
    }
    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AttendanceManagementSystem app =
                    new AttendanceManagementSystem();

            app.setVisible(true);
        });
    }
}
