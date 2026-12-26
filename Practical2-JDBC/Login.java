import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener
{
    JTextField username;
    JPasswordField password;
    JLabel msg;
    JButton login, reset;

    Login()
    {
        setTitle("Blood Bank Login");
        setSize(430, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel("Blood Bank Management System");
        title.setBounds(45, 45, 350, 35);
        title.setFont(new Font("Arial", Font.BOLD, 19));
        add(title);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(60, 120, 90, 25);
        add(l1);

        username = new JTextField();
        username.setBounds(155, 120, 180, 25);
        add(username);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(60, 160, 90, 25);
        add(l2);

        password = new JPasswordField();
        password.setBounds(155, 160, 180, 25);
        add(password);

        login = new JButton("Login");
        login.setBounds(85, 210, 110, 35);
        login.addActionListener(this);
        add(login);

        reset = new JButton("Reset");
        reset.setBounds(215, 210, 110, 35);
        reset.addActionListener(this);
        add(reset);

        msg = new JLabel("");
        msg.setBounds(65, 260, 300, 25);
        add(msg);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == login)
        {
            try
            {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE username = ? AND password = ?");
                ps.setString(1, username.getText());
                ps.setString(2, new String(password.getPassword()));

                ResultSet rs = ps.executeQuery();

                if(rs.next())
                {
                    new Dashboard();
                    this.dispose();
                }
                else
                {
                    msg.setText("Invalid username or password.");
                }

                rs.close();
                ps.close();
                con.close();
            }
            catch(Exception ex)
            {
                msg.setText("Database connection error.");
                System.out.println(ex);
            }
        }
        else if(e.getSource() == reset)
        {
            username.setText("");
            password.setText("");
            msg.setText("");
        }
    }
}
