import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BloodDonation extends JFrame implements ActionListener
{
    JTextField date, units;
    JComboBox<String> id, blood;
    JButton add, reset, back;
    JLabel msg;

    BloodDonation()
    {
        setTitle("Blood Donation Record");
        setSize(430, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel header = new JLabel("Blood Donation Record", JLabel.CENTER);
        header.setBounds(0, 0, 430, 45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        addLabel("Donor ID:", 30, 65);
        id = new JComboBox<String>();
        id.setBounds(150, 65, 150, 25);
        add(id);
        loadDonors();

        addLabel("Donation Date:", 30, 100);
        date = new JTextField();
        date.setBounds(150, 100, 150, 25);
        add(date);

        addLabel("Blood Group:", 30, 135);
        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        blood = new JComboBox<String>(groups);
        blood.setBounds(150, 135, 150, 25);
        add(blood);

        addLabel("Units Donated:", 30, 170);
        units = new JTextField("1");
        units.setBounds(150, 170, 150, 25);
        add(units);

        add = new JButton("Add");
        add.setBounds(35, 225, 100, 35);
        add(add);

        reset = new JButton("Reset");
        reset.setBounds(150, 225, 100, 35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(265, 225, 100, 35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(25, 275, 370, 25);
        add(msg);

        add.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void addLabel(String text, int x, int y)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 120, 25);
        add(l);
    }

    void loadDonors()
    {
        try
        {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT donor_id FROM donor");

            while(rs.next())
                id.addItem(rs.getString("donor_id"));

            rs.close();
            st.close();
            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == add)
        {
            if(id.getSelectedItem() == null || date.getText().equals("") ||
               units.getText().equals(""))
            {
                msg.setText("Register a donor and fill all details.");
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
                            "INSERT INTO donation (donor_id, donation_date, blood_group, units) " +
                            "VALUES (?, ?, ?, ?)");
                        ps.setString(1, id.getSelectedItem().toString());
                        ps.setString(2, date.getText());
                        ps.setString(3, blood.getSelectedItem().toString());
                        ps.setInt(4, n);
                        ps.executeUpdate();
                        ps.close();

                        PreparedStatement ps2 = con.prepareStatement(
                            "UPDATE inventory SET units = units + ? WHERE blood_group = ?");
                        ps2.setInt(1, n);
                        ps2.setString(2, blood.getSelectedItem().toString());
                        ps2.executeUpdate();
                        ps2.close();

                        con.close();
                        msg.setText("Donation recorded successfully.");
                    }
                }
                catch(NumberFormatException ex)
                {
                    msg.setText("Enter valid units.");
                }
                catch(Exception ex)
                {
                    msg.setText("Could not save donation.");
                    System.out.println(ex);
                }
            }
        }
        else if(e.getSource() == reset)
        {
            date.setText("");
            units.setText("1");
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
