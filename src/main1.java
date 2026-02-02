package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main1 extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7;

    String pin;
    main1(String pin){
        this.pin = pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);

        JLabel label = new JLabel("Please Select Your Transaction");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Raleway",Font.BOLD,28));
        label.setBounds(430,180,700,35);
        atmimage.add(label);

        b1 = new JButton("DEPOSIT");
        b1.setForeground(Color.white);
        b1.setBackground(new Color(65,125,128));
        b1.addActionListener(this);
        b1.setBounds(410,270,150,35);
        atmimage.add(b1);

        b2 = new JButton("CASH WITHDRAW");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.addActionListener(this);
        b2.setBounds(700,270,150,35);
        atmimage.add(b2);

        b3 = new JButton("FAST CASH");
        b3.setForeground(Color.white);
        b3.setBackground(new Color(65,125,128));
        b3.addActionListener(this);
        b3.setBounds(410,318,150,35);
        atmimage.add(b3);

        b4 = new JButton("MINI STATEMENT");
        b4.setForeground(Color.white);
        b4.setBackground(new Color(65,125,128));
        b4.addActionListener(this);
        b4.setBounds(700,318,150,35);
        atmimage.add(b4);

        b5 = new JButton("PIN CHANGE");
        b5.setForeground(Color.white);
        b5.setBackground(new Color(65,125,128));
        b5.addActionListener(this);
        b5.setBounds(410,366,150,35);
        atmimage.add(b5);

        b6 = new JButton("BALANCE ENQUIRY");
        b6.setForeground(Color.white);
        b6.setBackground(new Color(65,125,128));
        b6.addActionListener(this);
        b6.setBounds(700,366,150,35);
        atmimage.add(b6);

        b7 = new JButton("EXIT");
        b7.setForeground(Color.white);
        b7.setBackground(new Color(120, 60, 60));
        b7.addActionListener(this);
        b7.setBounds(700,414,150,35);
        atmimage.add(b7);





        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }
    public static void main(String[] args) {

        new main1("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==b1){
            new deposit(pin);
            setVisible(false);

        } else if (e.getSource()==b2) {
            new withdraw(pin);
            setVisible(false);
        }
        else if (e.getSource()==b3) {
            new fastcash(pin);
            setVisible(false);

        }
        else if (e.getSource()==b4) {
            new mini(pin);
            setVisible(false);
        }
        else if (e.getSource()==b5) {
                new changepin(pin);
                setVisible(false);
        }
        else if (e.getSource()==b6) {
            new balance(pin);
            setVisible(false);

        }
        else if (e.getSource()==b7) {
                System.exit(5);
        }

    }
}
