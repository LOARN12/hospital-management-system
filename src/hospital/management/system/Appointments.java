package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class Appointments extends JFrame {

    JTable table;

    public Appointments() {
        // Main panel
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(47, 93, 140));
        panel.setLayout(null);
        add(panel);

        // JTable
        table = new JTable();
        table.setBounds(10, 40, 870, 450);
        table.setBackground(new Color(47, 93, 140));
        table.setForeground(new Color(220, 220, 220));
        table.setFont(new Font("Tahoma", Font.BOLD, 13));
        panel.add(table);

        // Column labels
        JLabel label1 = new JLabel("No.");
        label1.setBounds(71, 11, 100, 14);
        label1.setFont(new Font("Tahoma", Font.BOLD, 14));
        label1.setForeground(Color.WHITE);
        panel.add(label1);

        JLabel label2 = new JLabel("Patient ID");
        label2.setBounds(230, 11, 100, 14);
        label2.setFont(new Font("Tahoma", Font.BOLD, 14));
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        JLabel label3 = new JLabel("Doctor");
        label3.setBounds(420, 11, 100, 14);
        label3.setFont(new Font("Tahoma", Font.BOLD, 14));
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        JLabel label4 = new JLabel("Date");
        label4.setBounds(610, 11, 100, 14);
        label4.setFont(new Font("Tahoma", Font.BOLD, 14));
        label4.setForeground(Color.WHITE);
        panel.add(label4);

        JLabel label5 = new JLabel("Time");
        label5.setBounds(780, 11, 100, 14);
        label5.setFont(new Font("Tahoma", Font.BOLD, 14));
        label5.setForeground(Color.WHITE);
        panel.add(label5);

        // Back button
        JButton backButton = new JButton("BACK");
        backButton.setBounds(450, 510, 120, 30);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        panel.add(backButton);

        backButton.addActionListener(e -> setVisible(false));

        // Load appointment data
        loadAppointments();

        setUndecorated(true);
        setSize(900, 600);
        setLayout(null);
        setLocation(300, 200);
        setVisible(true);
    }

    private void loadAppointments() {
        try {
            conn c = new conn();

            // Join with EMP_INFO to get doctor name
            String query = "SELECT a.Apm_Id AS 'No.', a.patient_id AS 'Patient ID', d.Name AS 'Doctor', " +
                    "a.appointment_date AS 'Date', a.appointment_time AS 'Time' " +
                    "FROM appointment a " +
                    "JOIN EMP_INFO d ON a.Doc_Id = d.Doc_Id";

            ResultSet rs = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Appointments();
    }
}