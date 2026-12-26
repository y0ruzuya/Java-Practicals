import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BloodRequest extends JFrame implements ActionListener
{
    JTextField hospital, units, date;
    JComboBox<String> blood;
    JButton submit, reset, back;
    JLabel msg;

    BloodRequest()
    {
        setTitle("Blood Request");
        setSize(430, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel header = new JLabel("Blood Request", JLabel.CENTER);
        header.setBounds(0, 0, 430, 45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        addLabel("Hospital Name:", 25, 65);
        hospital = new JTextField();
        hospital.setBounds(155, 65, 150, 25);
        add(hospital);

        addLabel("Blood Group:", 25, 100);
        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        blood = new JComboBox<String>(groups);
        blood.setBounds(155, 100, 150, 25);
        add(blood);

        addLabel("Units Required:", 25, 135);
        units = new JTextField();
        units.setBounds(155, 135, 150, 25);
        add(units);

        addLabel("Request Date:", 25, 170);
        date = new JTextField();
        date.setBounds(155, 170, 150, 25);
        add(date);

        submit = new JButton("Submit");
        submit.setBounds(30, 225, 100, 35);
        add(submit);

        reset = new JButton("Reset");
        reset.setBounds(145, 225, 100, 35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(260, 225, 100, 35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(25, 275, 380, 25);
        add(msg);

        submit.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void addLabel(String text, int x, int y)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 125, 25);
        add(l);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == submit)
        {
            if(hospital.getText().equals("") || units.getText().equals("") ||
               date.getText().equals(""))
            {
                msg.setText("Please fill all details.");
            }
            else
            {
                try
                {
                    int n = Integer.parseInt(units.getText());

                    if(n <= 0)
                    {
                        msg.setText("Units must be greater than zero.");
                    }
                    else
                    {
                        Connection con = DBConnection.getConnection();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO blood_request " +
                            "(hospital_name, blood_group, units, request_date) VALUES (?, ?, ?, ?)");
                        ps.setString(1, hospital.getText());
                        ps.setString(2, blood.getSelectedItem().toString());
                        ps.setInt(3, n);
                        ps.setString(4, date.getText());
                        ps.executeUpdate();

                        ps.close();
                        con.close();

                        msg.setText("Request registered successfully.");
                    }
                }
                catch(NumberFormatException ex)
                {
                    msg.setText("Enter valid units.");
                }
                catch(Exception ex)
                {
                    msg.setText("Could not save request.");
                    System.out.println(ex);
                }
            }
        }
        else if(e.getSource() == reset)
        {
            hospital.setText("");
            units.setText("");
            date.setText("");
            blood.setSelectedIndex(0);
            msg.setText("");
        }
        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }
}
