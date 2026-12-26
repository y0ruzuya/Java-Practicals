import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Reports extends JFrame implements ActionListener
{
    JRadioButton donor, donation, request, inventory;
    ButtonGroup group;
    JButton generate, back;
    JLabel result;

    Reports()
    {
        setTitle("Reports");
        setSize(600, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel header = new JLabel("Reports", JLabel.CENTER);
        header.setBounds(0, 0, 600, 40);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        JLabel l1 = new JLabel("Select Report:");
        l1.setBounds(20, 55, 120, 25);
        add(l1);

        donor = new JRadioButton("Donor Report");
        donation = new JRadioButton("Donation Report");
        request = new JRadioButton("Request Report");
        inventory = new JRadioButton("Inventory Report");

        donor.setBounds(20, 85, 140, 25);
        donation.setBounds(20, 115, 140, 25);
        request.setBounds(20, 145, 140, 25);
        inventory.setBounds(20, 175, 140, 25);

        group = new ButtonGroup();
        group.add(donor);
        group.add(donation);
        group.add(request);
        group.add(inventory);
        donor.setSelected(true);

        add(donor);
        add(donation);
        add(request);
        add(inventory);

        result = new JLabel("Select a report and click Generate.");
        result.setBounds(175, 65, 390, 140);
        add(result);

        generate = new JButton("Generate Report");
        generate.setBounds(175, 220, 150, 35);
        add(generate);

        back = new JButton("Back");
        back.setBounds(340, 220, 100, 35);
        add(back);

        generate.addActionListener(this);
        back.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == generate)
        {
            try
            {
                Connection con = DBConnection.getConnection();

                if(donor.isSelected())
                {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                        "SELECT * FROM donor ORDER BY rowid DESC LIMIT 1");

                    if(rs.next())
                    {
                        result.setText("<html>Donor ID: " + rs.getString("donor_id") +
                            "<br>Name: " + rs.getString("name") +
                            "<br>Age: " + rs.getInt("age") +
                            "<br>Gender: " + rs.getString("gender") +
                            "<br>Blood Group: " + rs.getString("blood_group") +
                            "<br>Phone: " + rs.getString("phone") + "</html>");
                    }
                    else
                        result.setText("No donor registered yet.");

                    rs.close();
                    st.close();
                }
                else if(donation.isSelected())
                {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                        "SELECT * FROM donation ORDER BY donation_no DESC LIMIT 1");

                    if(rs.next())
                    {
                        result.setText("<html>Donor ID: " + rs.getString("donor_id") +
                            "<br>Date: " + rs.getString("donation_date") +
                            "<br>Blood Group: " + rs.getString("blood_group") +
                            "<br>Units Donated: " + rs.getInt("units") + "</html>");
                    }
                    else
                        result.setText("No donation recorded yet.");

                    rs.close();
                    st.close();
                }
                else if(request.isSelected())
                {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                        "SELECT * FROM blood_request ORDER BY request_no DESC LIMIT 1");

                    if(rs.next())
                    {
                        result.setText("<html>Hospital: " + rs.getString("hospital_name") +
                            "<br>Blood Group: " + rs.getString("blood_group") +
                            "<br>Units: " + rs.getInt("units") +
                            "<br>Date: " + rs.getString("request_date") + "</html>");
                    }
                    else
                        result.setText("No request registered yet.");

                    rs.close();
                    st.close();
                }
                else if(inventory.isSelected())
                {
                    String report = "<html>Blood Inventory:";

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM inventory");

                    while(rs.next())
                    {
                        report = report + "<br>" + rs.getString("blood_group") +
                                 ": " + rs.getInt("units") + " units";
                    }

                    result.setText(report + "</html>");
                    rs.close();
                    st.close();
                }

                con.close();
            }
            catch(Exception ex)
            {
                result.setText("Could not generate report.");
                System.out.println(ex);
            }
        }
        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }
}
