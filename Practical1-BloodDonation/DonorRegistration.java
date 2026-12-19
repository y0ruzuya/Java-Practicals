import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DonorRegistration extends JFrame implements ActionListener
{
    JLabel msg;
    JTextField id,name,age,phone,address;

    JRadioButton male,female;
    ButtonGroup gender;

    JComboBox<String> blood;

    JButton register,reset,back;

    static String donorID,donorName,donorAge;
    static String donorGender,donorPhone,donorAddress,donorBlood;

    DonorRegistration()
    {
        setTitle("Donor Registration");
        setSize(430,480);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230,240,255));

        JLabel header = new JLabel("Donor Registration",JLabel.CENTER);
        header.setBounds(0,0,430,45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial",Font.BOLD,20));
        add(header);

        addLabel("Donor ID:",30,65);

        id = new JTextField("D001");
        id.setBounds(130,65,150,25);
        add(id);

        addLabel("Name:",30,100);

        name = new JTextField();
        name.setBounds(130,100,150,25);
        add(name);

        addLabel("Age:",30,135);

        age = new JTextField();
        age.setBounds(130,135,150,25);
        add(age);

        addLabel("Gender:",30,170);

        male = new JRadioButton("Male");
        male.setBounds(130,170,70,25);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(205,170,90,25);
        add(female);

        gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

        addLabel("Phone:",30,205);

        phone = new JTextField();
        phone.setBounds(130,205,150,25);
        add(phone);

        addLabel("Address:",30,240);

        address = new JTextField();
        address.setBounds(130,240,150,25);
        add(address);

        addLabel("Blood Group:",30,275);

        String groups[] = {"A+","A-","B+","B-","AB+","AB-","O+","O-"};

        blood = new JComboBox<String>(groups);
        blood.setBounds(130,275,150,25);
        add(blood);

        JLabel img = new JLabel(new ImageIcon("donor.png"));
        img.setBounds(300,90,100,100);
        add(img);

        register = new JButton("Register");
        register.setBounds(40,340,110,35);
        add(register);

        reset = new JButton("Reset");
        reset.setBounds(160,340,100,35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(270,340,100,35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(30,390,370,25);
        add(msg);

        register.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setVisible(true);
    }

    void addLabel(String text,int x,int y)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x,y,100,25);
        add(l);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == register)
        {
            if(id.getText().equals("") ||
               name.getText().equals("") ||
               age.getText().equals("") ||
               phone.getText().equals(""))
            {
                msg.setText("Please fill required details!");
            }
            else if(!male.isSelected() && !female.isSelected())
            {
                msg.setText("Please select gender!");
            }
            else
            {
                donorID = id.getText();
                donorName = name.getText();
                donorAge = age.getText();
                donorPhone = phone.getText();
                donorAddress = address.getText();
                donorBlood = blood.getSelectedItem().toString();

                if(male.isSelected())
                    donorGender = "Male";
                else
                    donorGender = "Female";

                msg.setText("Donor Registered Successfully!");
            }
        }

        else if(e.getSource() == reset)
        {
            id.setText("");
            name.setText("");
            age.setText("");
            phone.setText("");
            address.setText("");

            blood.setSelectedIndex(0);
            gender.clearSelection();

            msg.setText("");
        }

        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }

    public static void main(String args[])
    {
        new DonorRegistration();
    }
}