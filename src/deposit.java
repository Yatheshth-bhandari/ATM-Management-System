package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class deposit extends JFrame implements ActionListener {
    String pin;
    TextField textField;

    JButton depo,back;

    deposit(String pin){
        this.pin = pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);

        JLabel label1 = new JLabel("ENTER THE AMOUNT YOU WANT TO DEPOSIT");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Raleway",Font.BOLD,16));
        label1.setBounds(450,180,400,35);
        atmimage.add(label1);
        
        textField = new TextField();
        textField.setBackground(new Color(65,125,128));
        textField.setForeground(Color.WHITE);
        textField.setFont(new Font("Raleway",Font.BOLD,25));
        textField.setBounds(450,230,320,30);
        atmimage.add(textField);

        textField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (textField.getText().length() >= 6) {
                    e.consume();
                }
            }
        });

        depo = new JButton("DEPOSIT");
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
        new deposit("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
           try {
               String amount = textField.getText();
               Date date = new Date();
               if(e.getSource()==depo){
                   if(amount.equals("") || Integer.parseInt(amount)==0){
                       JOptionPane.showMessageDialog(null,"Please Enter The Amount");
                   }
                   else {
                       con c4 = new con();
                       String q1 = "Insert into bank values('" + pin + "','" + date + "','Deposit','" + amount + "')";
                       c4.statement.executeUpdate(q1);
                       JOptionPane.showMessageDialog(null,"Rs. : "+amount+" Deposited Successfully");
                       setVisible(false);
                       new main1(pin);


                   }
               } else if (e.getSource()==back) {
                   setVisible(false);
                   new main1(pin);
               }
           }
           catch (Exception ex) {
               ex.printStackTrace();
           }
    }
}
