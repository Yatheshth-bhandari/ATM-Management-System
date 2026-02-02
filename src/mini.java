package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener {

    String pin;
    JButton button,button2;
    mini(String pin){

        this.pin = pin;

        JLabel label1 = new JLabel();
        label1.setBounds(20,140,400,250);
        add(label1);

        JLabel label2 = new JLabel("Hello");
        label2.setFont(new Font("Calibri",Font.BOLD,22));
        label2.setBounds(150,20,200,20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20,80,300,20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20,400,300,20);
        add(label4);

        try {

            con c = new con();
            ResultSet resultSet = c.statement.executeQuery("select * from login where pin = '"+pin+"'");
            while (resultSet.next()){
                label3.setText("Card Number: "+ resultSet.getString("card_number").substring(0,4)+"XXXXXXXX"+ resultSet.getString("card_number").substring(12));
            }
        }

        catch (Exception ex) {
            ex.printStackTrace();
        }

        try {
            int balance =0;
            con c = new con();
            ResultSet result = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
            while (result.next()) {
                label1.setText(label1.getText() + "<html>"+result.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+result.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+result.getString("amount")+"<br><br><br><html>");



                if (result.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(result.getString("amount"));
                } else {
                    balance -= Integer.parseInt(result.getString("amount"));
                }
            }



            label4.setText("Your Total Balance is: "+balance);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        button = new JButton("EXIT");
        button.setForeground(Color.white);
        button.setBackground(Color.DARK_GRAY);
        button.addActionListener(this);
        button.setBounds(20,500,100,25);
        add(button);

        button2 = new JButton("BACK");
        button2.setForeground(Color.white);
        button2.setBackground(Color.DARK_GRAY);
        button2.addActionListener(this);
        button2.setBounds(20,450,100,25);
        add(button2);




        setLayout(null);
        getContentPane().setBackground(new Color(255,204,204));
        setSize(400,600);
        setLocation(20,20);
        setVisible(true);
    }


    public static void main(String[] args) {
            new mini("");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button2){
            new main1(pin);
        }
        setVisible(false);

    }
}
