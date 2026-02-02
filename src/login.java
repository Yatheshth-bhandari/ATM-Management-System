package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JLabel label1, label2, label3;
    JTextField cardtext;
    JPasswordField pinpassword;
    JButton button1,button2,button3;

    login(){
        super("ATM machine");

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image bank1 = bank.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon bank2 = new ImageIcon(bank1);
        JLabel bankimage = new JLabel(bank2);
        bankimage.setBounds(350,10,100,100);
        add(bankimage);

        ImageIcon card = new ImageIcon(ClassLoader.getSystemResource("icons/card.png"));
        Image card1 = card.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon card2 = new ImageIcon(card1);
        JLabel cardmage = new JLabel(card2);
        cardmage.setBounds(630,350,100,100);
        add(cardmage);

        label1 = new JLabel("Welcome to SBI ATM!");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("calibri",Font.BOLD,35));
        label1.setBounds(250,115,400,50);
        add(label1);

        label2 = new JLabel("Card Number: ");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("calibri",Font.BOLD,30));
        label2.setBounds(180,180,370,40);
        add(label2);

        cardtext = new JTextField(17);
        cardtext.setBounds(370,182,230,30);
        cardtext.setFont(new Font("Ariel",Font.BOLD , 22));
        add(cardtext);


        label3 = new JLabel("PIN: ");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("calibri",Font.BOLD,30));
        label3.setBounds(180,230,370,40);
        add(label3);

        pinpassword = new JPasswordField(17);
        pinpassword.setBounds(370,232,230,30);
        pinpassword.setFont(new Font("Ariel",Font.BOLD , 22));
        add(pinpassword);

        pinpassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (pinpassword.getPassword().length >= 6) {
                    e.consume();
                }
            }
        });

        button1 = new JButton("LOGIN");
        button1.setBounds(280,300,100,30);
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.DARK_GRAY);
        button1.addActionListener(this);
        button1.setFont(new Font("Ariel",Font.BOLD , 13));
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setBounds(390,300,100,30);
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.DARK_GRAY);
        button2.addActionListener(this);
        button2.setFont(new Font("Ariel",Font.BOLD , 13));
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setBounds(280,340,210,30);
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.DARK_GRAY);
        button3.addActionListener(this);
        button3.setFont(new Font("Ariel",Font.BOLD , 13));
        add(button3);



        ImageIcon back = new ImageIcon(ClassLoader.getSystemResource("icons/backbg.png"));
        Image back1 = back.getImage().getScaledInstance(850,480, Image.SCALE_DEFAULT);
        ImageIcon back2 = new ImageIcon(back1);
        JLabel backmage = new JLabel(back2);
        backmage.setBounds(0,0,850,480);
        add(backmage);



        setLayout(null);
        setSize(850,480);
        setLocation(450,200);
        setVisible(true);

    }

    public static void main(String[] args) {
            new login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            try {
                if(e.getSource()==button1){
                    con c5 = new con();
                    String cardnno = cardtext.getText();
                    String pin = new String(pinpassword.getPassword());;
                    String q = "select * from login where card_number ='"+cardnno+"' and pin = '"+pin+"'";
                    ResultSet resultSet = c5.statement.executeQuery(q);
                    if (pin.length() != 6) {
                        JOptionPane.showMessageDialog(null, "PIN must be exactly 6 digits");
                        return;
                    }
                    if(resultSet.next()){
                        setVisible(false);
                        new main1(pin);
                    } else if (!resultSet.next()) {
                        JOptionPane.showMessageDialog(null, "Wrong Credentials");
                    }


                }
                else if (e.getSource()==button2){
                        cardtext.setText("");
                        pinpassword.setText("");
                }
                else if(e.getSource()==button3) {
                            new signup();
                            setVisible(false);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
    }
}
