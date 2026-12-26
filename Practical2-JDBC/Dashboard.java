import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener
{
    JButton b1, b2, b3, b4, b5, b6, b7;

    Dashboard()
    {
        setTitle("Blood Bank Management System");
        setSize(700, 430);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JLabel header = new JLabel("Blood Bank Management System", JLabel.CENTER);
        header.setBounds(0, 0, 700, 80);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 23));
        add(header);

        b1 = new JButton("Dashboard");
        b1.setBounds(20, 105, 180, 35);
        add(b1);

        b2 = new JButton("Donor Registration");
        b2.setBounds(20, 150, 180, 35);
        add(b2);

        b3 = new JButton("Blood Donation");
        b3.setBounds(20, 195, 180, 35);
        add(b3);

        b4 = new JButton("Blood Request");
        b4.setBounds(20, 240, 180, 35);
        add(b4);

        b5 = new JButton("Blood Inventory");
        b5.setBounds(20, 285, 180, 35);
        add(b5);

        b6 = new JButton("Reports");
        b6.setBounds(20, 330, 180, 35);
        add(b6);

        b7 = new JButton("Logout");
        b7.setBounds(220, 330, 120, 35);
        add(b7);

        JLabel info = new JLabel("<html><h2>Welcome</h2>Manage donors, donations,<br>requests and blood stock.</html>");
        info.setBounds(270, 130, 330, 150);
        info.setFont(new Font("Arial", Font.PLAIN, 18));
        add(info);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == b2)
        {
            new DonorRegistration();
            this.dispose();
        }
        else if(e.getSource() == b3)
        {
            new BloodDonation();
            this.dispose();
        }
        else if(e.getSource() == b4)
        {
            new BloodRequest();
            this.dispose();
        }
        else if(e.getSource() == b5)
        {
            new BloodInventory();
            this.dispose();
        }
        else if(e.getSource() == b6)
        {
            new Reports();
            this.dispose();
        }
        else if(e.getSource() == b7)
        {
            new Login();
            this.dispose();
        }
    }
}
