package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class AddAppointment extends JFrame implements ActionListener {

    Choice patientChoice, doctorChoice;
    JTextField textDate, textTime;
    JLabel dateLabel;
    JButton b1, b2;

    public AddAppointment() {

        // Main panel
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(47, 93, 140));
        panel.setLayout(null);
        add(panel);

        // Title
        JLabel title = new JLabel("ADD APPOINTMENT");
        title.setBounds(118, 11, 260, 53);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        panel.add(title);

        // Patient label & dropdown
        JLabel labelPatient = new JLabel("Patient ID :");
        labelPatient.setBounds(35, 100, 200, 14);
        labelPatient.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPatient.setForeground(Color.WHITE);
        panel.add(labelPatient);

        patientChoice = new Choice();
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("SELECT Number FROM Patient_Info");
            while (rs.next()) {
                patientChoice.add(rs.getString("Number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        patientChoice.setBounds(271, 100, 150, 20);
        patientChoice.setBackground(new Color(3, 45, 48));
        patientChoice.setForeground(Color.WHITE);
        panel.add(patientChoice);

        // Doctor label & dropdown
        JLabel labelDoctor = new JLabel("Doctor :");
        labelDoctor.setBounds(35, 150, 200, 14);
        labelDoctor.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDoctor.setForeground(Color.WHITE);
        panel.add(labelDoctor);

        doctorChoice = new Choice();
        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("SELECT Doc_Id, Name FROM EMP_INFO");
            while (rs.next()) {
                doctorChoice.add(rs.getString("Doc_Id") + " - " + rs.getString("Name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        doctorChoice.setBounds(271, 150, 200, 20);
        doctorChoice.setBackground(new Color(3, 45, 48));
        doctorChoice.setForeground(Color.WHITE);
        panel.add(doctorChoice);

        // Appointment Date
        JLabel labelDate = new JLabel("Appointment Date :");
        labelDate.setBounds(35, 200, 200, 14);
        labelDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDate.setForeground(Color.WHITE);
        panel.add(labelDate);

        textDate = new JTextField();
        textDate.setBounds(271, 200, 150, 20);
        panel.add(textDate);

        // Appointment Time
        JLabel labelTime = new JLabel("Appointment Time :");
        labelTime.setBounds(35, 250, 200, 14);
        labelTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelTime.setForeground(Color.WHITE);
        panel.add(labelTime);

        textTime = new JTextField();
        textTime.setBounds(271, 250, 150, 20);
        panel.add(textTime);

        // Created Time display
        JLabel labelNow = new JLabel("Created Time :");
        labelNow.setBounds(35, 300, 200, 14);
        labelNow.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelNow.setForeground(Color.WHITE);
        panel.add(labelNow);

        Date date = new Date();
        dateLabel = new JLabel("" + date);
        dateLabel.setBounds(271, 300, 280, 14);
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(dateLabel);

        // ADD Button
        b1 = new JButton("ADD");
        b1.setBounds(100, 430, 120, 30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);

        // BACK Button
        b2 = new JButton("BACK");
        b2.setBounds(260, 430, 120, 30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        panel.add(b2);

        setUndecorated(true);
        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            String patient = patientChoice.getSelectedItem();
            String doctorItem = doctorChoice.getSelectedItem();
            String docId = doctorItem.split(" - ")[0]; // Extract Doc_Id
            String appDate = textDate.getText();
            String appTime = textTime.getText();

            // Basic validation
            if (appDate.isEmpty() || appTime.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter both date and time");
                return;
            }

            try {
                conn c = new conn();
                String q = "INSERT INTO appointment (patient_id, Doc_Id, appointment_date, appointment_time) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = c.connection.prepareStatement(q);
                pst.setString(1, patient);
                pst.setString(2, docId);
                pst.setDate(3, java.sql.Date.valueOf(appDate));
                pst.setString(4, appTime);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "Appointment Added Successfully");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == b2) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddAppointment();
    }
}