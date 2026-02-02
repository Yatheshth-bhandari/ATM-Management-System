package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class balance extends JFrame implements ActionListener {
    JLabel label2;
    JButton depo;
    String pin;
    balance(String pin){
        this.pin = pin;


        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);

        JLabel label1 = new JLabel("Your Current Balance is Rs. ");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Raleway",Font.BOLD,16));
        label1.setBounds(430,180,400,35);
        atmimage.add(label1);

        label2 = new JLabel();
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Raleway",Font.BOLD,16));
        label2.setBounds(430,225,400,35);
        atmimage.add(label2);

        depo = new JButton("BACK");
        depo.setBackground(new Color(65,125,128));
        depo.setForeground(Color.WHITE);
        depo.addActionListener(this);
        depo.setBounds(700,405,158,35);
        atmimage.add(depo);

        int balance =0;
        try {
            con c = new con();
            ResultSet result = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            while (result.next()){
                if(result.getString("type").equals("Deposit")){
                    balance+=Integer.parseInt(result.getString("amount"));
                }
                else {
                    balance-=Integer.parseInt(result.getString("amount"));
                }
            }
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
        label2.setText(""+balance);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    public static void main(String[] args) {
        new balance("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main1(pin);

    }
}
