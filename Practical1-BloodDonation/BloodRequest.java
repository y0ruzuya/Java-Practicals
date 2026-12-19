import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BloodRequest extends JFrame implements ActionListener
{
    JTextField hospital, units, date;
    JComboBox<String> blood;
    JButton submit, reset, back;
    JLabel msg;

    static String hospitalName, requestBlood, requestUnits, requestDate;

    BloodRequest()
    {
        setTitle("Blood Request");
        setSize(430,340);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230,240,255));

        JLabel header = new JLabel("Blood Request",JLabel.CENTER);
        header.setBounds(0,0,430,45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial",Font.BOLD,20));
        add(header);

        JLabel l1 = new JLabel("Hospital Name:");
        l1.setBounds(25,65,120,25);
        add(l1);

        hospital = new JTextField();
        hospital.setBounds(145,65,150,25);
        add(hospital);

        JLabel l2 = new JLabel("Required Blood Group:");
        l2.setBounds(25,100,140,25);
        add(l2);

        String groups[] = {"A+","A-","B+","B-","AB+","AB-","O+","O-"};

        blood = new JComboBox<String>(groups);
        blood.setBounds(165,100,130,25);
        add(blood);

        JLabel l3 = new JLabel("Units Required:");
        l3.setBounds(25,135,120,25);
        add(l3);

        units = new JTextField();
        units.setBounds(145,135,150,25);
        add(units);

        JLabel l4 = new JLabel("Request Date:");
        l4.setBounds(25,170,120,25);
        add(l4);

        date = new JTextField();
        date.setBounds(145,170,150,25);
        add(date);

        JLabel img = new JLabel(new ImageIcon("hospital.png"));
        img.setBounds(315,90,90,90);
        add(img);

        submit = new JButton("Submit");
        submit.setBounds(30,225,100,35);
        add(submit);

        reset = new JButton("Reset");
        reset.setBounds(145,225,100,35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(260,225,100,35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(25,270,380,25);
        add(msg);

        submit.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == submit)
        {
            if(hospital.getText().equals("") ||
               units.getText().equals("") ||
               date.getText().equals(""))
            {
                msg.setText("Please fill all details!");
            }
            else
            {
                hospitalName = hospital.getText();
                requestBlood = blood.getSelectedItem().toString();
                requestUnits = units.getText();
                requestDate = date.getText();

                msg.setText("Request Registered Successfully!");
            }
        }

        if(e.getSource() == reset)
        {
            hospital.setText("");
            units.setText("");
            date.setText("");
            blood.setSelectedIndex(0);
            msg.setText("");
        }

        if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }

    public static void main(String args[])
    {
        new BloodRequest();
    }
}