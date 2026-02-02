package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class signup3 extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton s,c;
    String formno;



    signup3(String formno){
        this.formno=formno;

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image bank1 = bank.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon bank2 = new ImageIcon(bank1);
        JLabel bankimage = new JLabel(bank2);
        bankimage.setBounds(100,10,100,100);
        add(bankimage);


        JLabel l1 = new JLabel("Page 3 :-");
        l1.setFont(new Font("Raleway",Font.BOLD,27));
        l1.setBounds(280 ,30,400,40);
        add(l1);

        JLabel l2 = new JLabel("Account Details");
        l2.setFont(new Font("Raleway",Font.BOLD,27));
        l2.setBounds(240 ,70,600,40);
        add(l2);

        JLabel l3 = new JLabel("Account Type");
        l3.setFont(new Font("Raleway",Font.BOLD,23));
        l3.setBounds(100,140,200,30);
        add(l3);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway",Font.BOLD,20));
        r1.setBackground(new Color(220, 225, 230));
        r1.setBounds(100,180,200,30);
        add(r1);

        r2 = new JRadioButton("Current Account");
        r2.setFont(new Font("Raleway",Font.BOLD,20));
        r2.setBackground(new Color(220, 225, 230));
        r2.setBounds(350,180,200,30);
        add(r2);

        r3 = new JRadioButton("Fixed Deposit Account");
        r3.setFont(new Font("Raleway",Font.BOLD,20));
        r3.setBackground(new Color(220, 225, 230));
        r3.setBounds(100,220,250,30);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway",Font.BOLD,20));
        r4.setBackground(new Color(220, 225, 230));
        r4.setBounds(350,220,300,30);
        add(r4);

        ButtonGroup b = new ButtonGroup();
        b.add(r1);
        b.add(r2);
        b.add(r3);
        b.add(r4);

        JLabel l4 = new JLabel("Card Number");
        l4.setFont(new Font("Raleway",Font.BOLD,23));
        l4.setBounds(100,300,200,30);
        add(l4);

        JLabel l5 = new JLabel("XXXX-XXXX-XXXX-4652");
        l5.setFont(new Font("Raleway",Font.BOLD,23));
        l5.setBounds(330,300,300,30);
        add(l5);

        JLabel l6 = new JLabel("PIN");
        l6.setFont(new Font("Raleway",Font.BOLD,23));
        l6.setBounds(100,350,200,30);
        add(l6);

        JLabel l7 = new JLabel("XXXX");
        l7.setFont(new Font("Raleway",Font.BOLD,23));
        l7.setBounds(330,350,200,30);
        add(l7);

        JLabel l8 = new JLabel("Services Required");
        l8.setFont(new Font("Raleway",Font.BOLD,23));
        l8.setBounds(100,450,250,30);
        add(l8);

        c1 = new JCheckBox("ATM CARD");
        c1.setFont(new Font("Raleway",Font.BOLD,20));
        c1.setBackground(new Color(220, 225, 230));
        c1.setBounds(100,500,200,30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Raleway",Font.BOLD,20));
        c2.setBackground(new Color(220, 225, 230));
        c2.setBounds(350,500,200,30);
        add(c2);

        
        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Raleway",Font.BOLD,20));
        c3.setBackground(new Color(220, 225, 230));
        c3.setBounds(100,550,200,30);
        add(c3);

        c4 = new JCheckBox("E-mail Alerts");
        c4.setFont(new Font("Raleway",Font.BOLD,20));
        c4.setBackground(new Color(220, 225, 230));
        c4.setBounds(350,550,200,30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Raleway",Font.BOLD,20));
        c5.setBackground(new Color(220, 225, 230));
        c5.setBounds(100,600,200,30);
        add(c5);

        c6 = new JCheckBox("E-statement");
        c6.setFont(new Font("Raleway",Font.BOLD,20));
        c6.setBackground(new Color(220, 225, 230));
        c6.setBounds(350,600,200,30);
        add(c6);

        c7 = new JCheckBox("I here by declares that the above endeed details correct to the best of my knowledge.",true);
        c7.setFont(new Font("Raleway",Font.BOLD,15));
        c7.setBackground(new Color(220, 225, 230));
        c7.setBounds(100,660,700,20);
        add(c7);

        JLabel l11 = new JLabel("Form No:");
        l11.setFont(new Font("Raleway",Font.BOLD,22));
        l11.setBounds(600,10,120,30);
        add(l11);

        JLabel l12 = new JLabel(formno);
        l12.setFont(new Font("Raleway",Font.BOLD,22));
        l12.setBounds(700,10,80,30);
        add(l12);

        s= new JButton("Submit");
        s.setFont(new Font("Raleway",Font.BOLD,16));
        s.setBackground(Color.DARK_GRAY);
        s.setForeground(Color.WHITE);
        s.addActionListener(this);
        s.setBounds(250,720,100,30);
        add(s);

        c= new JButton("Cancel");
        c.setFont(new Font("Raleway",Font.BOLD,16));
        c.setBackground(Color.DARK_GRAY);
        c.setForeground(Color.WHITE);
        c.addActionListener(this);
        c.setBounds(420,720,100,30);
        add(c);






        setLayout(null);
        setSize(850,800);
        setLocation(400,20);
        getContentPane().setBackground(new Color(220, 225, 230));
        setVisible(true);


    }




    public static void main(String[] args) {
        new signup3("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String atype = null;
        if(r1.isSelected()){
            atype = "Saving Account";

        }
        else if (r2.isSelected()) {
            atype = "Current Account";
        }
        else if (r3.isSelected()) {
            atype = "Fixed Deposit Account";
        }
        else if(r4.isSelected()){
            atype = "Recurring Deposit Account";
        }



        Random ran = new Random();
        long first7 = (ran.nextLong()%90000000L)+1409963000000000L;

        String cardno= "" + Math.abs(first7);
        long first3 = (ran.nextLong()%900000L)+100000L;
        String pin = "" + Math.abs(first3);

        String fac = "";
        if(c1.isSelected()){
            fac+="ATM Card ";
        }
        if (c2.isSelected()){
            fac+="Internet Banking ";
        } if (c3.isSelected()) {
            fac+="Mobile Banking ";
        } if (c4.isSelected()) {
            fac+="E-mail Alerts ";
        } if (c5.isSelected()) {
            fac+="Cheque Book ";
        }
        if(c6.isSelected()){
            fac+="E-Statement ";
        }
        try {

            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please accept the terms and conditions");
                return;
            }

            if(e.getSource()==s){
                if(atype.equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the fields");
                }
                else {
                    con c3 = new con();
                    String q1 = "Insert into signupthree values('" + formno + "','" + atype + "','" + cardno + "','" + pin + "','" + fac + "')";
                    String q2 = "Insert into login values('" + formno + "','" + cardno + "','"  + pin + "')";
                    c3.statement.executeUpdate(q1);
                    c3.statement.executeUpdate(q2);
                    new deposit(pin);
                    JOptionPane.showMessageDialog(null,"Card Number : "+cardno+"\n Pin : "+pin);
                    setVisible(false);
                }
            }
            else if (e.getSource()==c) {
                System.exit(0);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }


    }
}
