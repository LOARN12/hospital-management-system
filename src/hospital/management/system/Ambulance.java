package hospital.management.system;

import com.mysql.cj.protocol.Resultset;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame {

    Ambulance(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(47,93,140));
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(47,93,140));
        table.setForeground(new Color(220,220,220));
        table.setFont(new Font("Tahoma", Font.BOLD, 13));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "select * from Ambulance";
            Resultset resultset = (Resultset) c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel((ResultSet) resultset));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("Name");
        label1.setBounds(71,11,100,14);
        label1.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label1);

        JLabel label2 = new JLabel("Gender");
        label2.setBounds(230,11,100,14);
        label2.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label2);

        JLabel label3 = new JLabel("Car Name");
        label3.setBounds(420,11,100,14);
        label3.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label3);

        JLabel label4 = new JLabel("Status");
        label4.setBounds(610,11,100,14);
        label4.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label4);

        JLabel label5 = new JLabel("Location");
        label5.setBounds(780,11,100,14);
        label5.setFont(new Font("Tahoma", Font.BOLD,14));
        panel.add(label5);



        JButton button = new JButton("BACK");
        button.setBounds(450,510,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setUndecorated(true);
        setSize(900,600);
        setLayout(null);
        setLocation(300,200);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Ambulance();
    }
}
