import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;

public class form {

    public static void main(String[] args)
    {
        JFrame f = new JFrame("My Frame");
        JPanel p = new JPanel();
        JTextField tf = new JTextField();
        
        JLabel l = new JLabel ("Enter The Name:");
       

        p.setLayout(null);
    //  p.setBackground(Color.LIGHT_GRAY);
        l.setBounds(10, 30, 150, 30);
        tf.setBounds(150, 30, 100, 30);
        
        f.add(p);
        p.add(l);
        p.add(tf);

        JLabel l1 = new JLabel ("Select Subjects:");
         
        l1.setBounds(10,90,100,30);

        p.add(l1);
        
        JCheckBox c = new JCheckBox("Java");
        JCheckBox c1 = new JCheckBox("Python");
        JCheckBox c2 = new JCheckBox("C#");
        c.setBounds(130,90,100,30);
        c1.setBounds(230,90,100,30);
        c2.setBounds(330,90,100,30);
        p.add(c);
        p.add(c1);
        p.add(c2);

        JLabel l2 = new JLabel ("Select Gender:");
        JRadioButton rb = new JRadioButton ("MALE");
        JRadioButton rb1 = new JRadioButton ("FEMALE"); 
        ButtonGroup bg = new ButtonGroup();

        l2.setBounds(10,150,100,30);
        rb.setBounds(130,150,100,30);
        rb1.setBounds(230,150,100,30);

        p.add(l2);
        bg.add(rb);
        bg.add(rb1);
        p.add(rb);
        p.add(rb1);

        JLabel l3 =new JLabel ("Select Subjects:");

        String branch[]=
        {
            "BCA",
            "BSC",
            "MCA",
            "MSC"
        };  
        JList <String> ls = new JList <>(branch);
        JScrollPane s = new JScrollPane(ls);
        ls.setBounds(130,205,100,40);
        s.setBounds(130,205,100,20);
        l3.setBounds(10,200,100,30);
        p.add(s); 
        p.add(l3);

        JButton b = new JButton ("Submit");
        
        b.setBounds(120,270,100,30);
        p.add(b);

        f.setVisible(true);
        f.setSize(400,400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
