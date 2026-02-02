package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class signup2 extends JFrame implements ActionListener {

    JComboBox comboBox,comboBox2,comboBox3,comboBox4,comboBox5,comboBox6;
    JTextField textpan,textaadhar;
    JRadioButton y,n;
    JButton next;
    String formno;
    signup2(String formno){

        super("APPLICATION SIGNUP");

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image bank1 = bank.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon bank2 = new ImageIcon(bank1);
        JLabel bankimage = new JLabel(bank2);
        bankimage.setBounds(100,10,100,100);
        add(bankimage);

        this.formno = formno;

        JLabel l1 = new JLabel("Page 2 :-");
        l1.setFont(new Font("Raleway",Font.BOLD,27));
        l1.setBounds(330 ,30,600,40);
        add(l1);

        JLabel l2 = new JLabel("Additional Details");
        l2.setFont(new Font("Raleway",Font.BOLD,27));
        l2.setBounds(280,60,600,40);
        add(l2);

        JLabel l3 = new JLabel("Religion");
        l3.setFont(new Font("Raleway",Font.BOLD,22));
        l3.setBounds(100,120,100,30);
        add(l3);

        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian","Jewish","Other"};
        comboBox = new JComboBox(religion);
        comboBox.setBackground(new Color(220, 225, 230));
        comboBox.setFont(new Font("Raleway",Font.BOLD,18));
        comboBox.setBounds(350,120,320,30);
        add(comboBox);

        JLabel l4 = new JLabel("Category");
        l4.setFont(new Font("Raleway",Font.BOLD,22));
        l4.setBounds(100,170,100,30);
        add(l4);

        String category[] = {"General", "OBC", "SC", "ST","Other"};
        comboBox2 = new JComboBox(category);
        comboBox2.setBackground(new Color(220, 225, 230));
        comboBox2.setFont(new Font("Raleway",Font.BOLD,18));
        comboBox2.setBounds(350,170,320,30);
        add(comboBox2);

        JLabel l5 = new JLabel("Income");
        l5.setFont(new Font("Raleway",Font.BOLD,22));
        l5.setBounds(100,220,100,30);
        add(l5);

        String income[] = {"< 1 Lakh", "1-5 Lakh", "5-8 Lakh", ">5 Lakh"};
        comboBox3 = new JComboBox(income);
        comboBox3.setBackground(new Color(220, 225, 230));
        comboBox3.setFont(new Font("Raleway",Font.BOLD,18));
        comboBox3.setBounds(350,220,320,30);
        add(comboBox3);

        JLabel l6 = new JLabel("Education");
        l6.setFont(new Font("Raleway",Font.BOLD,22));
        l6.setBounds(100,270,200,30);
        add(l6);

        String education[] = {"Non-Graduate","Graduate","Post-Graduate","Doctarate","Other"};
        comboBox4 = new JComboBox(education);
        comboBox4.setBackground(new Color(220, 225, 230));
        comboBox4.setFont(new Font("Raleway",Font.BOLD,18));
        comboBox4.setBounds(350,270,320,30);
        add(comboBox4);

        JLabel l7 = new JLabel("Occupation");
        l7.setFont(new Font("Raleway",Font.BOLD,22));
        l7.setBounds(100,320,150,30);
        add(l7);

        String occupation[] = {"Student","Salaried","Self-employed","Buisness","Retired","Other"};
        comboBox5 = new JComboBox(occupation);
        comboBox5.setBackground(new Color(220, 225, 230));
        comboBox5.setFont(new Font("Raleway",Font.BOLD,18));
        comboBox5.setBounds(350,320,320,30);
        add(comboBox5);


        JLabel l8 = new JLabel("Pan number");
        l8.setFont(new Font("Raleway",Font.BOLD,22));
        l8.setBounds(100,400,150,30);
        add(l8);

        textpan = new JTextField();
        textpan.setBounds(350,400,320,30);
        textpan.setFont(new Font("Caliber",Font.BOLD,20));
        textpan.setBackground(new Color(220, 225, 230));
        add(textpan);

        textpan.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();
                int len = textpan.getText().length();

                if (len >= 10) {
                    e.consume();
                    return;
                }

                if (len < 5) {
                    if (!Character.isLetter(ch)) {
                        e.consume();
                    }
                }

                else if (len < 9) {
                    if (!Character.isDigit(ch)) {
                        e.consume();
                    }
                }

                else {
                    if (!Character.isLetter(ch)) {
                        e.consume();
                    }
                }
            }

            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {

                textpan.setText(textpan.getText().toUpperCase());
            }
        });

        JLabel l9 = new JLabel("Aadhar number");
        l9.setFont(new Font("Raleway",Font.BOLD,22));
        l9.setBounds(100,450,200,30);
        add(l9);



        textaadhar = new JTextField();
        textaadhar.setBounds(350,450,320,30);
        textaadhar.setFont(new Font("Caliber",Font.BOLD,20));
        textaadhar.setBackground(new Color(220, 225, 230));
        add(textaadhar);


        textaadhar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (textaadhar.getText().length() >= 12) {
                    e.consume();
                }
            }
        });

        JLabel l10 = new JLabel("Existing Account");
        l10.setFont(new Font("Raleway",Font.BOLD,22));
        l10.setBounds(100,500,200,30);
        add(l10);

        y = new JRadioButton("Yes");
        y.setBounds(350,500,100,30);
        y.setBackground(new Color(220, 225, 230));
        y.setFont(new Font("Caliber",Font.BOLD,18));
        add(y);

        n = new JRadioButton("No");
        n.setBounds(500,500,100,30);
        n.setBackground(new Color(220, 225, 230));
        n.setFont(new Font("Caliber",Font.BOLD,18));
        add(n);

        ButtonGroup buttonGroup4 = new ButtonGroup();
        buttonGroup4.add(y);
        buttonGroup4.add(n);

        JLabel l11 = new JLabel("Form No:");
        l11.setFont(new Font("Raleway",Font.BOLD,22));
        l11.setBounds(600,10,120,30);
        add(l11);

        JLabel l12 = new JLabel(formno);
        l12.setFont(new Font("Raleway",Font.BOLD,22));
        l12.setBounds(700,10,80,30);
        add(l12);

        next = new JButton("Next");
        next.setForeground(Color.white);
        next.setBackground(Color.DARK_GRAY);
        next.setBounds(570,640,110,30);
        next.addActionListener(this);
        next.setFont(new Font("Raleway",Font.BOLD,23));
        add(next);








        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(220, 225, 230));
        setVisible(true);
    }
    public static void main(String[] args) {
        new signup2("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String rel = (String) comboBox.getSelectedItem();
        String category = (String) comboBox2.getSelectedItem();
        String income = (String) comboBox3.getSelectedItem();
        String education = (String) comboBox4.getSelectedItem();
        String occupation = (String) comboBox5.getSelectedItem();
        String pan = textpan.getText();
        String aadhar = textaadhar.getText();

        String existing = null;
        if(y.isSelected()){
            existing = "Yes";
        }
        else if (n.isSelected()) {
            existing = "No";
        }

        try {
            if (aadhar.length() != 12) {
                JOptionPane.showMessageDialog(null, "Aadhar must be exactly 12 digits");
                return;
            }
            if (!pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]$")) {
                JOptionPane.showMessageDialog(null, "Invalid PAN number format");
                return;
            }
            if(textpan.getText().equals("") || textaadhar.getText().equals("") || existing==null){
                JOptionPane.showMessageDialog(null, "Fill all fields");
            }
            else {
                con con2 = new con();
                String q = "Insert into signuptwo values('" + formno + "','" + rel + "','" + category + "','" + income + "','" + education + "','" + occupation + "','" + pan + "','" + aadhar + "','" + existing + "')";
                con2.statement.executeUpdate(q);
                new signup3(formno);
                setVisible(false);
            }






        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
}
