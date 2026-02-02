package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class fastcash extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;


    fastcash(String pin){
        this.pin=pin;

        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);

        JLabel label = new JLabel("Please Select Withdrawl Amount");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Raleway",Font.BOLD,28));
        label.setBounds(420,180,700,23);
        atmimage.add(label);

        b1 = new JButton("Rs. 100");
        b1.setForeground(Color.white);
        b1.setBackground(new Color(65,125,128));
        b1.addActionListener(this);
        b1.setBounds(410,270,150,35);
        atmimage.add(b1);

        b2 = new JButton("Rs. 500");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.addActionListener(this);
        b2.setBounds(700,270,150,35);
        atmimage.add(b2);

        b3 = new JButton("Rs. 1000");
        b3.setForeground(Color.white);
        b3.setBackground(new Color(65,125,128));
        b3.addActionListener(this);
        b3.setBounds(410,318,150,35);
        atmimage.add(b3);

        b4 = new JButton("Rs. 2000");
        b4.setForeground(Color.white);
        b4.setBackground(new Color(65,125,128));
        b4.addActionListener(this);
        b4.setBounds(700,318,150,35);
        atmimage.add(b4);

        b5 = new JButton("Rs. 5000");
        b5.setForeground(Color.white);
        b5.setBackground(new Color(65,125,128));
        b5.addActionListener(this);
        b5.setBounds(410,366,150,35);
        atmimage.add(b5);

        b6 = new JButton("Rs. 10000");
        b6.setForeground(Color.white);
        b6.setBackground(new Color(65,125,128));
        b6.addActionListener(this);
        b6.setBounds(700,366,150,35);
        atmimage.add(b6);

        b7 = new JButton("BACK");
        b7.setForeground(Color.white);
        b7.setBackground(new Color(65,125,128));
        b7.addActionListener(this);
        b7.setBounds(700,414,150,35);
        atmimage.add(b7);





        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);


    }




    public static void main(String[] args) {
        new fastcash("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b7){
            setVisible(false);
            new main1(pin);
        }
        else {
            String amount = ((JButton)e.getSource()).getText().replaceAll("[^0-9]", "");
            con c = new con();
            Date date = new Date();
            try {
                ResultSet result = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                int balance = 0;
                while (result.next()) {
                    if (result.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(result.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(result.getString("amount"));
                    }
                }

                if (e.getSource()!=b7 && balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Your Account Balance is Insufficent");
                    return;
                }
                c.statement.executeUpdate("Insert into bank values('" + pin + "','" + date + "','Withdrawl','" + amount + "')");
                JOptionPane.showMessageDialog(null, "Rs. : " + amount + " Debited Successfully");

            }
            catch (Exception ex){
                ex.printStackTrace();
            }
            setVisible(false);
            new main1(pin);

        }

    }
}
