package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class AddAppointment extends JFrame implements ActionListener {

    Choice patientChoice, doctorChoice;

    JTextField textDate, textTime;

    JLabel dateLabel;

    JButton b1, b2;

    AddAppointment() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setBackground(new Color(47, 93, 140));
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("ADD APPOINTMENT");
        title.setBounds(118, 11, 260, 53);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        panel.add(title);

        JLabel labelPatient = new JLabel("Patient ID :");
        labelPatient.setBounds(35, 100, 200, 14);
        labelPatient.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelPatient.setForeground(Color.WHITE);
        panel.add(labelPatient);

        patientChoice = new Choice();

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select Number from Patient_Info");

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

        JLabel labelDoctor = new JLabel("Doctor :");
        labelDoctor.setBounds(35, 150, 200, 14);
        labelDoctor.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDoctor.setForeground(Color.WHITE);
        panel.add(labelDoctor);

        doctorChoice = new Choice();

        try {
            conn c = new conn();
            ResultSet rs = c.statement.executeQuery("select Name from EMP_INFO ");

            while (rs.next()) {
                doctorChoice.add(rs.getString("Name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        doctorChoice.setBounds(271, 150, 150, 20);
        doctorChoice.setBackground(new Color(3, 45, 48));
        doctorChoice.setForeground(Color.WHITE);
        panel.add(doctorChoice);

        JLabel labelDate = new JLabel("Appointment Date :");
        labelDate.setBounds(35, 200, 200, 14);
        labelDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelDate.setForeground(Color.WHITE);
        panel.add(labelDate);

        textDate = new JTextField();
        textDate.setBounds(271, 200, 150, 20);
        panel.add(textDate);

        JLabel labelTime = new JLabel("Appointment Time :");
        labelTime.setBounds(35, 250, 200, 14);
        labelTime.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelTime.setForeground(Color.WHITE);
        panel.add(labelTime);

        textTime = new JTextField();
        textTime.setBounds(271, 250, 150, 20);
        panel.add(textTime);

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

        b1 = new JButton("ADD");
        b1.setBounds(100, 430, 120, 30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);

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
            String doctor = doctorChoice.getSelectedItem();
            String appDate = textDate.getText();
            String appTime = textTime.getText();

            try {

                conn c = new conn();

                String q = "insert into appointment(patient_id,doctor_name,appointment_date,appointment_time) "
                        + "values ('"+patient+"','"+doctor+"','"+appDate+"','"+appTime+"')";

                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Appointment Added Successfully");
                setVisible(false);

            } catch (Exception E) {
                E.printStackTrace();
            }

        } else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new AddAppointment();
    }
}