package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;



public class signup extends JFrame implements ActionListener {

    public void allowOnlyLetters(JTextField field) {
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isLetter(ch) && ch != ' ') {
                    e.consume();
                }
            }
        });
    }


    JRadioButton m,f,m1,m2;

    JTextField textname, textfname, textemail, textaddress, textcity, textpin, textstate;

    JButton next;

    JDateChooser datachooser;

    Random rand = new Random();
    long first = (rand.nextLong()%9000L) + 1000L;

    String first1 = " " + Math.abs(first);

    signup(){
        super("APPLICATION SIGNUP");

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image bank1 = bank.getImage().getScaledInstance(100,90, Image.SCALE_DEFAULT);
        ImageIcon bank2 = new ImageIcon(bank1);
        JLabel bankimage = new JLabel(bank2);
        bankimage.setBounds(25,20,100,100);
        add(bankimage);

        JLabel label1 = new JLabel("APPLICATION NUMBER :"+first1);
        label1.setBounds(210,20,600,49);
        label1.setFont(new Font("Caliber",Font.BOLD,25));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setBounds(330,70,600,30);
        label2.setFont(new Font("Caliber",Font.BOLD,25));
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setBounds(285,100,600,30);
        label3.setFont(new Font("Caliber",Font.BOLD,25));
        add(label3);

        JLabel labelname = new JLabel("Name :");
        labelname.setBounds(100,190,100,30);
        labelname.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelname);

        textname = new JTextField();
        textname.setBounds(280,193,300,30);
        textname.setFont(new Font("Caliber",Font.BOLD,20));
        add(textname);
        textname.setBorder(new LineBorder(new Color(207,207,207),1));
        allowOnlyLetters(textname);




        JLabel labelfname = new JLabel("Father's Name :");
        labelfname.setBounds(100,240,200,30);
        labelfname.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelfname);

        textfname = new JTextField();
        textfname.setBounds(280,243,300,30);
        textfname.setFont(new Font("Caliber",Font.BOLD,20));
        textfname.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textfname);
        allowOnlyLetters(textfname);


        JLabel dob = new JLabel("Date of Birth :");
        dob.setBounds(100,290,200,30);
        dob.setFont(new Font("Caliber",Font.BOLD,22));
        add(dob);

        datachooser = new JDateChooser();
        datachooser.setForeground(new Color(105,105,105));
        datachooser.setBounds(280,290,300,30);
        datachooser.setBorder(new LineBorder(new Color(207,207,207),1));

        add(datachooser);

        JLabel labelgender = new JLabel("Gender :");
        labelgender.setBounds(100,340,200,30);
        labelgender.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelgender);

        m = new JRadioButton("Male");
        m.setBounds(280,340,100,30);
        m.setBackground(new Color(220, 225, 230));
        m.setFont(new Font("Caliber",Font.BOLD,18));
        add(m);

        f = new JRadioButton("Female");
        f.setBounds(380,340,200,30);
        f.setBackground(new Color(220, 225, 230));
        f.setFont(new Font("Caliber",Font.BOLD,18));
        add(f);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(m);
        buttonGroup.add(f);

        JLabel labelemail = new JLabel("Email Id :");
        labelemail.setBounds(100,390,200,30);
        labelemail.setFont(new Font("Caliber",Font.BOLD,22));

        add(labelemail);

        textemail = new JTextField();
        textemail.setBounds(280,393,300,30);
        textemail.setFont(new Font("Caliber",Font.BOLD,20));
        textemail.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textemail);

        JLabel labelms = new JLabel("Marital Status :");
        labelms.setBounds(100,440,200,30);
        labelms.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelms);

        m1 = new JRadioButton("Married");
        m1.setBounds(280,440,100,30);
        m1.setBackground(new Color(220, 225, 230));
        m1.setFont(new Font("Caliber",Font.BOLD,18));
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setBounds(380,440,200,30);
        m2.setBackground(new Color(220, 225, 230));
        m2.setFont(new Font("Caliber",Font.BOLD,18));
        add(m2);

        ButtonGroup b1 = new ButtonGroup();
        b1.add(m1);
        b1.add(m2);

        JLabel labeladdress = new JLabel("Address :");
        labeladdress.setBounds(100,490,200,30);
        labeladdress.setFont(new Font("Caliber",Font.BOLD,22));
        add(labeladdress);

        textaddress = new JTextField();
        textaddress.setBounds(280,493,300,30);
        textaddress.setFont(new Font("Caliber",Font.BOLD,20));
        textaddress.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textaddress);

        JLabel labelcity = new JLabel("City :");
        labelcity.setBounds(100,540,200,30);
        labelcity.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelcity);


        textcity = new JTextField();
        textcity.setBounds(280,543,300,30);
        textcity.setFont(new Font("Caliber",Font.BOLD,20));
        textcity.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textcity);
        allowOnlyLetters(textcity);

        JLabel labelpin = new JLabel("Pin Code:");
        labelpin.setBounds(100,590,200,30);
        labelpin.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelpin);

        textpin = new JTextField();
        textpin.setBounds(280,593,300,30);
        textpin.setFont(new Font("Caliber",Font.BOLD,20));
        textpin.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textpin);

        textpin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char ch = e.getKeyChar();

                if (!Character.isDigit(ch)) {
                    e.consume();
                }

                if (textpin.getText().length() >= 6) {
                    e.consume();
                }
            }
        });

        JLabel labelstate = new JLabel("State :");
        labelstate.setBounds(100,640,200,30);
        labelstate.setFont(new Font("Caliber",Font.BOLD,22));
        add(labelstate);

        textstate = new JTextField();
        textstate.setBounds(280,643,300,30);
        textstate.setFont(new Font("Caliber",Font.BOLD,20));
        textstate.setBorder(new LineBorder(new Color(207,207,207),1));

        add(textstate);
        allowOnlyLetters(textstate);

        next = new JButton("Next");
        next.setFont(new Font("Caliber",Font.BOLD,20));
        next.setBackground(Color.DARK_GRAY);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        next.setBounds(380,690,90,30);
        add(next);








        getContentPane().setBackground(new Color(220, 225, 230));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);
    }

    public static void main(String[] args) {
        new signup();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formno = first1;
        String name = textname.getText();
        String fname = textfname.getText();
        String dob =((JTextField) datachooser.getDateEditor().getUiComponent()).getText();
        String gen = null;
        if(m.isSelected()){
            gen = "Male";
        }
        else if(f.isSelected()){
            gen = "Female";
        }
        String email = textemail.getText();

        String married = null;
        if(m1.isSelected()){
            married = "Married";
        }
        else if (m2.isSelected()) {
           married = "Unmarried";
        }


        String address = textaddress.getText();
        String city = textcity.getText();
        String pin = textpin.getText();
        String state = textstate.getText();

        try {
            if (pin.length() != 6) {
                JOptionPane.showMessageDialog(null, "PIN must be exactly 6 digits");
                return;
            }
            if(textname.getText().equals("") || textfname.getText().equals("") ||  textemail.getText().equals("") || textcity.getText().equals("") || textaddress.getText().equals("")  || textstate.getText().equals("") || married==null || gen== null) {
                JOptionPane.showMessageDialog(null, "Fill all fields");
            }
              else{
                    con con1 = new con();
                    String q = "Insert into signup values('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gen + "','" + email + "','" + married + "','" + address + "','" + city + "','" + pin + "','" + state + "')";
                    con1.statement.executeUpdate(q);
                    new signup2(formno);
                    setVisible(false);
                }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
