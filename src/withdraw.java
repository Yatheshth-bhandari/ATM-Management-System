package bank.management.system;

import javax.swing.*;
import javax.xml.crypto.Data;
import javax.xml.transform.Result;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class withdraw extends JFrame implements ActionListener {

    String pin;
    TextField textField;

    JButton depo,back;

    withdraw(String pin){
        this.pin = pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);

        JLabel label1 = new JLabel("ENTER THE AMOUNT YOU WANT TO WITHDRAW");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Raleway",Font.BOLD,16));
        label1.setBounds(450,180,400,35);
        atmimage.add(label1);

        JLabel label11 = new JLabel("(Max 10000Rs)");
        label11.setForeground(Color.WHITE);
        label11.setFont(new Font("Raleway",Font.BOLD,16));
        label11.setBounds(550,215,400,20);
        atmimage.add(label11);

        textField = new TextField();
        textField.setBackground(new Color(65,125,128));
        textField.setForeground(Color.WHITE);
        textField.setFont(new Font("Raleway",Font.BOLD,25));
        textField.setBounds(450,250,320,30);
        atmimage.add(textField);

        textField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (textField.getText().length() >= 5) {
                    e.consume();
                }
            }
        });

        depo = new JButton("WITHDRAW");
        depo.setBackground(new Color(65,125,128));
        depo.setForeground(Color.WHITE);
        depo.addActionListener(this);
        depo.setBounds(700,362,158,35);
        atmimage.add(depo);

        back = new JButton("BACK");
        back.setBackground(new Color(65,125,128));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setBounds(700,406,158,35);
        atmimage.add(back);




        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }



    public static void main(String[] args) {
        new withdraw("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == depo) {
        try {
                String amount = textField.getText();
                Date date = new Date();
                if(Integer.parseInt(amount)>10000){
                    JOptionPane.showMessageDialog(null,"Max Limit is 10,000 Rs.");
                }

            if(Integer.parseInt(amount)==0){
                JOptionPane.showMessageDialog(null,"Enter a Valid Amount");
            }
                if (textField.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please Enter The Amount");
                } else {
                    con c = new con();
                    ResultSet result = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                    int balance = 0;
                    while (result.next()) {
                        if (result.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(result.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(result.getString("amount"));
                        }
                    }
                    if (e.getSource()!=back &&balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Your Account Balance is Insufficent");
                        return;
                    }
                    c.statement.executeUpdate("Insert into bank values('" + pin + "','" + date + "','Withdrawl','" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. : " + amount + " Debited Successfully");
                    setVisible(false);
                    new main1(pin);


                }


            } catch(Exception ex){
                ex.printStackTrace();
            }
        } else if (e.getSource()==back) {
            setVisible(false);
            new main1(pin);
        }


    }
}
