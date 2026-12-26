import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DonorRegistration extends JFrame implements ActionListener
{
    JTextField id, name, age, phone, address;
    JRadioButton male, female;
    ButtonGroup gender;
    JComboBox<String> blood;
    JButton register, reset, back;
    JLabel msg;

    DonorRegistration()
    {
        setTitle("Donor Registration");
        setSize(430, 480);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel header = new JLabel("Donor Registration", JLabel.CENTER);
        header.setBounds(0, 0, 430, 45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        addLabel("Donor ID:", 30, 65);
        id = new JTextField();
        id.setBounds(130, 65, 150, 25);
        add(id);

        addLabel("Name:", 30, 100);
        name = new JTextField();
        name.setBounds(130, 100, 150, 25);
        add(name);

        addLabel("Age:", 30, 135);
        age = new JTextField();
        age.setBounds(130, 135, 150, 25);
        add(age);

        addLabel("Gender:", 30, 170);
        male = new JRadioButton("Male");
        male.setBounds(130, 170, 70, 25);
        female = new JRadioButton("Female");
        female.setBounds(205, 170, 90, 25);
        add(male);
        add(female);

        gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

        addLabel("Phone:", 30, 205);
        phone = new JTextField();
        phone.setBounds(130, 205, 150, 25);
        add(phone);

        addLabel("Address:", 30, 240);
        address = new JTextField();
        address.setBounds(130, 240, 150, 25);
        add(address);

        addLabel("Blood Group:", 30, 275);
        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        blood = new JComboBox<String>(groups);
        blood.setBounds(130, 275, 150, 25);
        add(blood);

        register = new JButton("Register");
        register.setBounds(30, 340, 110, 35);
        add(register);

        reset = new JButton("Reset");
        reset.setBounds(155, 340, 100, 35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(270, 340, 100, 35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(25, 390, 370, 25);
        add(msg);

        register.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void addLabel(String text, int x, int y)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 100, 25);
        add(l);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == register)
        {
            if(id.getText().equals("") || name.getText().equals("") ||
               age.getText().equals("") || phone.getText().equals(""))
            {
                msg.setText("Please fill required details.");
            }
            else if(!male.isSelected() && !female.isSelected())
            {
                msg.setText("Please select gender.");
            }
            else
            {
                try
                {
                    int donorAge = Integer.parseInt(age.getText());
                    if(donorAge <= 0)
                    {
                        msg.setText("Enter a valid age.");
                    }
                    else
                    {
                        String donorGender = "Male";
                        if(female.isSelected())
                            donorGender = "Female";

                        Connection con = DBConnection.getConnection();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO donor VALUES (?, ?, ?, ?, ?, ?, ?)");
                        ps.setString(1, id.getText());
                        ps.setString(2, name.getText());
                        ps.setInt(3, donorAge);
                        ps.setString(4, donorGender);
                        ps.setString(5, phone.getText());
                        ps.setString(6, address.getText());
                        ps.setString(7, blood.getSelectedItem().toString());

                        ps.executeUpdate();
                        ps.close();
                        con.close();

                        msg.setText("Donor registered successfully.");
                    }
                }
                catch(NumberFormatException ex)
                {
                    msg.setText("Enter a valid age.");
                }
                catch(Exception ex)
                {
                    msg.setText("Could not register donor. Check Donor ID.");
                    System.out.println(ex);
                }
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
}
