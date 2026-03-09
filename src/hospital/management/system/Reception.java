package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception(){

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(5, 160,1525, 670);
        panel.setBackground(new Color(135,206,235));
        add(panel);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5, 5,1525, 150);
        panel1.setBackground(new Color(245, 245, 245));
        add(panel1);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/docsnop.jpg"));
        Image image = i1.getImage().getScaledInstance(250,200,Image.SCALE_DEFAULT);
        ImageIcon i2= new ImageIcon(image);
        JLabel label = new JLabel(i2);
        label.setBounds(1300, 0, 250, 200);
        panel1.add(label);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/CRYO.png"));
        Image image1 = i11.getImage().getScaledInstance(300,100,Image.SCALE_DEFAULT);
        ImageIcon i22= new ImageIcon(image1);
        JLabel label1 = new JLabel(i22);
        label1.setBounds(1000, 50, 300, 100);
        panel1.add(label1);

        JButton btn1 = new JButton("Add New Patient");
        btn1.setBounds(30, 20, 200, 30);
        btn1.setBackground(new Color(135,206,235));
        panel1.add(btn1);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new NEW_PATIENT();

            }
        });

        JButton btn2 = new JButton("Room");
        btn2.setBounds(250, 20, 200, 30);
        btn2.setBackground(new Color(135,206,235));
        panel1.add(btn2);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Room();
            }
        });

        JButton btn3 = new JButton("Department");
        btn3.setBounds(470, 20, 200, 30);
        btn3.setBackground(new Color(135,206,235));
        panel1.add(btn3);
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Department();
            }
        });

        JButton btn4 = new JButton("All Employee Info");
        btn4.setBounds(30, 70, 200, 30);
        btn4.setBackground(new Color(135,206,235));
        panel1.add(btn4);
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Employee_info();

            }
        });

        JButton btn5 = new JButton("Patient Info");
        btn5.setBounds(250, 70, 200, 30);
        btn5.setBackground(new Color(135,206,235));
        panel1.add(btn5);
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new All_Patient_Info();
            }
        });

        JButton btn6 = new JButton("Patient Discharge");
        btn6.setBounds(470, 70, 200, 30);
        btn6.setBackground(new Color(135,206,235));
        panel1.add(btn6);
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new patient_discharge();
            }
        });

        JButton btn7 = new JButton("Update Patient Details");
        btn7.setBounds(30, 120, 200, 30);
        btn7.setBackground(new Color(135,206,235));
        panel1.add(btn7);
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new update_patient_details();
            }
        });

        JButton btn8 = new JButton("Hospital Ambulance");
        btn8.setBounds(250, 120, 200, 30);
        btn8.setBackground(new Color(135,206,235));
        panel1.add(btn8);
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulance();
            }
        });

        JButton btn9 = new JButton("Search Room");
        btn9.setBounds(470, 120, 200, 30);
        btn9.setBackground(new Color(135,206,235));
        panel1.add(btn9);
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new SearchRoom();
            }
        });

        JButton btn10 = new JButton("Logout");
        btn10.setBounds(690, 20, 200, 30);
        btn10.setBackground(new Color(255,206,235));
        panel1.add(btn10);
        btn10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
           setVisible(false);
           new Login();
            }
        });

        JButton btn11 = new JButton("Add Appointment");
        btn11.setBounds(690, 70, 200, 30);
        btn11.setBackground(new Color(135,206,235));
        panel1.add(btn11);
        btn11.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new AddAppointment();

            }
        });



        JButton btn12 = new JButton("Appointments");
        btn12.setBounds(690, 120, 200, 30);
        btn12.setBackground(new Color(135,206,235));
        panel1.add(btn12);
        btn12.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new Appointments();

            }
        });


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setTitle("CRYO MED-CORE");
        setSize(1950,1090);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setVisible(true);
    }

   public static void main(String[] args) {
       new Reception();

    }
}
