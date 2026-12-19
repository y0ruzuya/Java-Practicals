import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener
{
    JLabel img, title, l1, l2, msg;
    JTextField t1;
    JPasswordField t2;
    JButton login, reset;

    Login()
    {
        setTitle("Blood Bank Login");
        setSize(430, 370);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(240,245,255));

        img = new JLabel(new ImageIcon("blood.png"));
        img.setBounds(180, 10, 60, 70);
        add(img);

        title = new JLabel("Blood Bank Management System");
        title.setBounds(45, 90, 350, 35);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title);

        l1 = new JLabel("Username:");
        l1.setBounds(60, 155, 90, 25);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(155, 155, 180, 25);
        add(t1);

        l2 = new JLabel("Password:");
        l2.setBounds(60, 195, 90, 25);
        add(l2);

        t2 = new JPasswordField();
        t2.setBounds(155, 195, 180, 25);
        add(t2);

        login = new JButton("Login");
        login.setBounds(85, 245, 110, 35);
        login.addActionListener(this);
        add(login);

        reset = new JButton("Reset");
        reset.setBounds(215, 245, 110, 35);
        reset.addActionListener(this);
        add(reset);

        msg = new JLabel("");
        msg.setBounds(80, 290, 300, 25);
        add(msg);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == login)
        {
            String user = t1.getText();
            String pass = new String(t2.getPassword());

            if(user.equals("admin") && pass.equals("1234"))
            {
                new Dashboard();
                this.dispose();
            }
            else
            {
                msg.setText("Invalid Username or Password!");
            }
        }

        if(e.getSource() == reset)
        {
            t1.setText("");
            t2.setText("");
            msg.setText("");
        }
    }

    public static void main(String args[])
    {
        new Login();
    }
}