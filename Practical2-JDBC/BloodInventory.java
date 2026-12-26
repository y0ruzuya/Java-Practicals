import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BloodInventory extends JFrame implements ActionListener
{
    JLabel stock[];
    JButton refresh, back;

    BloodInventory()
    {
        setTitle("Blood Inventory");
        setSize(520, 280);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel header = new JLabel("Blood Inventory", JLabel.CENTER);
        header.setBounds(0, 0, 520, 45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        add(header);

        stock = new JLabel[8];
        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

        int x = 100;
        int y = 65;

        for(int i = 0; i < 8; i++)
        {
            stock[i] = new JLabel(groups[i], JLabel.CENTER);
            stock[i].setBounds(x, y, 90, 40);
            stock[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            add(stock[i]);

            x = x + 100;

            if(i == 3)
            {
                x = 100;
                y = 115;
            }
        }

        refresh = new JButton("Refresh");
        refresh.setBounds(155, 180, 100, 35);
        add(refresh);

        back = new JButton("Back");
        back.setBounds(270, 180, 100, 35);
        add(back);

        refresh.addActionListener(this);
        back.addActionListener(this);

        updateStock();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void updateStock()
    {
        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

        try
        {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT units FROM inventory WHERE blood_group = ?");

            for(int i = 0; i < groups.length; i++)
            {
                ps.setString(1, groups[i]);
                ResultSet rs = ps.executeQuery();

                if(rs.next())
                    stock[i].setText(groups[i] + " : " + rs.getInt("units"));

                rs.close();
            }

            ps.close();
            con.close();
        }
        catch(Exception e)
        {
            stock[0].setText("Database error");
            System.out.println(e);
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == refresh)
            updateStock();
        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }
}
