package bank.management.system;

import javax.print.DocFlavor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class changepin extends JFrame implements ActionListener {

    JButton b1,back;
    JPasswordField p1,p2;
    String pin;

    changepin(String pin){
        this.pin = pin;
        ImageIcon atm = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image atm1 = atm.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon atm2 = new ImageIcon(atm1);
        JLabel atmimage = new JLabel(atm2);
        atmimage.setBounds(0,0,1550,830);
        add(atmimage);


        JLabel label1 = new JLabel("CHANGE YOUR PIN");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Raleway",Font.BOLD,16));
        label1.setBounds(450,180,400,35);
        atmimage.add(label1);

        JLabel label2 = new JLabel("NEW PIN: ");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Raleway",Font.BOLD,16));
        label2.setBounds(450,220,150,35);
        atmimage.add(label2);
        
        p1 = new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.setFont(new Font("Raleway",Font.BOLD,25));
        p1.setBounds(650,220,200,35);
        atmimage.add(p1);

        p1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (p1.getPassword().length >= 6) {
                    e.consume();
                }
            }
        });

        JLabel label3 = new JLabel("Re-Enter NEW PIN: ");
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("Raleway",Font.BOLD,16));
        label3.setBounds(450,270,200,35);
        atmimage.add(label3);

        p2 = new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.WHITE);
        p2.setFont(new Font("Raleway",Font.BOLD,25));
        p2.setBounds(650,270,200,35);
        atmimage.add(p2);

        p2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (p2.getPassword().length >= 6) {
                    e.consume();
                }
            }
        });


        b1 = new JButton("CHANGE");
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        b1.setBounds(700,362,158,35);
        atmimage.add(b1);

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
        new changepin("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            String pin1 = new String(p1.getPassword());
            String pin2 = new String(p2.getPassword());


            if(!pin1.equals(pin2)){
                JOptionPane.showMessageDialog(null,"ENTERED PIN DOESN'T MATCH");
                return;
            }
            if(e.getSource()==b1){
                if(p1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"ENTER NEW PIN");
                    return;
                }
                if(p2.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Re-ENTER NEW PIN");
                    return;
                }
                if (pin1.length() != 6 || pin2.length() != 6) {
                    JOptionPane.showMessageDialog(null, "PIN must be exactly 4 digits");
                    return;
                }
                con c = new con();
                String q1 ="update bank set pin = '"+pin1+"' where pin = '"+pin+"'";
                String q2 ="update login set pin = '"+pin1+"' where pin = '"+pin+"'";
                String q3 ="update signupthree set pin = '"+pin1+"' where pin = '"+pin+"'";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);

                JOptionPane.showMessageDialog(null,"PIN Change Successfully");
                setVisible(false);
                new main1(pin);
            }
            else if (e.getSource()==back) {
                setVisible(false);
                new main1(pin);

            }


        }
        catch (Exception ex){
            ex.printStackTrace();;
        }



    }
}
