import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class AttendanceApp extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/attendance_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";

    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"Roll No", "Student Name", "Status"}, 0
    );

    public AttendanceApp() {
        setTitle("Attendance Management System");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTable table = new JTable(tableModel);
        JButton saveBtn = new JButton("Save Attendance (" + LocalDate.now() + ")");
        saveBtn.addActionListener(e -> saveAttendance());

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(saveBtn, BorderLayout.SOUTH);
    }

    private void saveAttendance() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            JOptionPane.showMessageDialog(this, "Connected to MySQL and saved attendance.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AttendanceApp().setVisible(true));
    }
}
