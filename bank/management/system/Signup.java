package bank.management.system;

import javax.imageio.spi.ImageWriterSpi;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Struct;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    Random ran=new Random();
    long first4=(ran.nextLong()%9000L)+1000L;
    String first=" "+Math.abs(first4);


    JLabel label1,label2,label3,labelName,labelFname,DOB,labelG,labelEmail,labelMS,labelAdd,labelcity,labelpin,labelstate;
    JTextField textName,textFName,textEmail,textAdd,textcity,textpin,textstate;
    JDateChooser dateChooser;
    JRadioButton r1,r2,M1,M2,M3;
    JButton next;
    Signup(){
        super("Application Form");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        label1=new JLabel("Application Form No:"+first);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("Raleway",Font.BOLD,38));
        add(label1);

        label2=new JLabel("Page 1");
        label2.setBounds(330,70,600,30);
        label2.setFont(new Font("Raleway",Font.BOLD,20));
        add(label2);

        label3=new JLabel("Personal Details");
        label3.setFont(new Font("Raleway",Font.BOLD,21));
        label3.setBounds(290,120,600,30);
        add(label3);

        labelName=new JLabel("Name :");
        labelName.setFont(new Font("Raleway",Font.BOLD,20));
        labelName.setBounds(100,190,100,30);
        add(labelName);

        JLabel starname=new JLabel("*");
        starname.setFont(new Font("Raleway",Font.BOLD,20));
        starname.setForeground(Color.red);
        starname.setBounds(170,190,20,30);
        add(starname);

        textName=new JTextField();
        textName.setFont(new Font("Raleway",Font.BOLD,20));
        textName.setBounds(300,190,400,30);
        add(textName);

        labelFname=new JLabel("Father's Name :");
        labelFname.setFont(new Font("Raleway",Font.BOLD,20));
        labelFname.setBounds(100,240,200,30);
        add(labelFname);

        JLabel starfname=new JLabel("*");
        starfname.setFont(new Font("Raleway",Font.BOLD,20));
        starfname.setForeground(Color.red);
        starfname.setBounds(250,240,20,30);
        add(starfname);

        textFName=new JTextField();
        textFName.setFont(new Font("Raleway",Font.BOLD,20));
        textFName.setBounds(300,240,400,30);
        add(textFName);



        DOB=new JLabel("Date Of Birth :");
        DOB.setFont(new Font("Raleway",Font.BOLD,20));
        DOB.setBounds(100,340,200,30);
        add(DOB);

        dateChooser=new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);

        labelG=new JLabel("Gender :");
        labelG.setFont(new Font("Raleway",Font.BOLD,20));
        labelG.setBounds(100,290,200,30);
        add(labelG);

        r1=new JRadioButton("Male");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(22,255,228));
        r1.setBounds(300,290,60,30);
        add(r1);

        r2=new JRadioButton("Female");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(22,255,228));
        r2.setBounds(450,290,90,30);
        add(r2);

        //to select only one button
        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        labelEmail=new JLabel("Email Address :");
        labelEmail.setFont(new Font("Raleway",Font.BOLD,20));
        labelEmail.setBounds(100,390,200,30);
        add(labelEmail);

        JLabel starename=new JLabel("*");
        starename.setFont(new Font("Raleway",Font.BOLD,20));
        starename.setForeground(Color.red);
        starename.setBounds(250,390,20,30);
        add(starename);

        textEmail=new JTextField();
        textEmail.setBounds(300,390,400,30);
        textEmail.setFont(new Font("Raleways",Font.BOLD,20));
        add(textEmail);

        labelMS=new JLabel("Marital Status :");
        labelMS.setFont(new Font("Raleway",Font.BOLD,20));
        labelMS.setBounds(100,440,200,30);
        add(labelMS);

        M1=new JRadioButton("Married");
        M1.setBounds(300,440,100,30);
        M1.setBackground(new Color(22,255,228));
        M1.setFont(new Font("Raleway",Font.BOLD,14));
        add(M1);

        M2=new JRadioButton("Unmarried");
        M2.setBounds(450,440,100,30);
        M2.setBackground(new Color(22,255,228));
        M2.setFont(new Font("Raleway",Font.BOLD,14));
        add(M2);

        M3=new JRadioButton("Other");
        M3.setBounds(620,440,100,30);
        M3.setBackground(new Color(22,255,228));
        M3.setFont(new Font("Raleway",Font.BOLD,14));
        add(M3);

        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(M1);
        buttonGroup1.add(M2);
        buttonGroup1.add(M3);



        labelAdd=new JLabel("Address :");
        labelAdd.setFont(new Font("Raleway",Font.BOLD,20));
        labelAdd.setBounds(100,490,200,30);
        add(labelAdd);

        textAdd=new JTextField();
        textAdd.setFont(new Font("Raleway",Font.BOLD,20));
        textAdd.setBounds(300,490,400,30);
        add(textAdd);

        labelcity=new JLabel("City :");
        labelcity.setFont(new Font("Raleway",Font.BOLD,20));
        labelcity.setBounds(100,540,200,30);
        add(labelcity);

        textcity=new JTextField();
        textcity.setFont(new Font("Raleway",Font.BOLD,20));
        textcity.setBounds(300,540,400,30);
        add(textcity);

        labelpin=new JLabel("Pin Code :");
        labelpin.setFont(new Font("Raleway",Font.BOLD,20));
        labelpin.setBounds(100,590,200,30);
        add(labelpin);

        textpin=new JTextField();
        textpin.setFont(new Font("Raleway", Font.BOLD,20));
        textpin.setBounds(300,590,400,30);
        add(textpin);

        labelstate=new JLabel("State :");
        labelstate.setFont(new Font("Raleway",Font.BOLD,20));
        labelstate.setBounds(100,640,200,30);
        add(labelstate);

        textstate=new JTextField();
        textstate.setFont(new Font("Raleway",Font.BOLD,20));
        textstate.setBounds(300,640,400,30);
        add(textstate);

        next=new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(new Color(22,255,228));
        next.setForeground(Color.BLACK);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);



        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,850);
        setLocation(360,40);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formno=first;
        String name=textName.getText();
        String fname=textFName.getText();
        String dob=((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(r1.isSelected()){
            gender="Male";
        }else if(r2.isSelected()){
            gender="Female";
        }
        String email=textEmail.getText();
        String marital=null;
        if(M1.isSelected()){
            marital="Married";
        }
        else if(M2.isSelected()){
            marital="Unmaarried";
        }
        else if(M3.isSelected()){
            marital="Other";
        }
        String address=textAdd.getText();
        String city=textcity.getText();
        String pincode=textpin.getText();
        String state=textstate.getText();

        try{
            if(textName.getText().equals("")|| textFName.getText().equals("")|| textEmail.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");

            }else{
                Conn conn1=new Conn();
                String q="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                conn1.statement.executeUpdate(q);
                new signup2(formno);
                setVisible(false);
            }
        } catch (Exception E)
        {
            E.printStackTrace();

        }

    }

    public static void main(String[] args) {
        new Signup();

    }
}
