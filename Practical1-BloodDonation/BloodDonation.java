import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BloodDonation extends JFrame implements ActionListener
{
    JTextField date,units;

    JComboBox<String> id,blood;

    JButton add,reset,back;

    JLabel msg;

    static String donationID,donationDate;
    static String donationBlood,donationUnits;

    BloodDonation()
    {
        setTitle("Blood Donation Record");
        setSize(430,340);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230,240,255));

        JLabel header = new JLabel("Blood Donation Record",JLabel.CENTER);
        header.setBounds(0,0,430,45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial",Font.BOLD,20));
        add(header);

        JLabel l1 = new JLabel("Donor ID:");
        l1.setBounds(30,65,120,25);
        add(l1);

        String ids[];

        if(DonorRegistration.donorID == null)
            ids = new String[]{"No donor registered"};
        else
            ids = new String[]{DonorRegistration.donorID};

        id = new JComboBox<String>(ids);
        id.setBounds(150,65,150,25);
        add(id);

        JLabel l2 = new JLabel("Donation Date:");
        l2.setBounds(30,100,120,25);
        add(l2);

        date = new JTextField();
        date.setBounds(150,100,150,25);
        add(date);

        JLabel l3 = new JLabel("Blood Group:");
        l3.setBounds(30,135,120,25);
        add(l3);

        String groups[] = {"A+","A-","B+","B-","AB+","AB-","O+","O-"};

        blood = new JComboBox<String>(groups);
        blood.setBounds(150,135,150,25);
        add(blood);

        JLabel l4 = new JLabel("Units Donated:");
        l4.setBounds(30,170,120,25);
        add(l4);

        units = new JTextField("1");
        units.setBounds(150,170,150,25);
        add(units);

        JLabel img = new JLabel(new ImageIcon("donation.png"));
        img.setBounds(320,90,80,90);
        add(img);

        add = new JButton("Add");
        add.setBounds(40,225,100,35);
        add(add);

        reset = new JButton("Reset");
        reset.setBounds(150,225,100,35);
        add(reset);

        back = new JButton("Back");
        back.setBounds(260,225,100,35);
        add(back);

        msg = new JLabel("");
        msg.setBounds(30,270,370,25);
        add(msg);

        add.addActionListener(this);
        reset.addActionListener(this);
        back.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == add)
        {
            if(DonorRegistration.donorID == null)
            {
                msg.setText("Register a donor first!");
            }
            else if(date.getText().equals("") || units.getText().equals(""))
            {
                msg.setText("Please fill all details!");
            }
            else
            {
                try
                {
                    int n = Integer.parseInt(units.getText());

                    if(n <= 0)
                    {
                        msg.setText("Units must be greater than zero!");
                    }
                    else
                    {
                        String bg = blood.getSelectedItem().toString();

                        if(bg.equals("A+"))
                            BloodInventory.aPos += n;
                        else if(bg.equals("A-"))
                            BloodInventory.aNeg += n;
                        else if(bg.equals("B+"))
                            BloodInventory.bPos += n;
                        else if(bg.equals("B-"))
                            BloodInventory.bNeg += n;
                        else if(bg.equals("AB+"))
                            BloodInventory.abPos += n;
                        else if(bg.equals("AB-"))
                            BloodInventory.abNeg += n;
                        else if(bg.equals("O+"))
                            BloodInventory.oPos += n;
                        else if(bg.equals("O-"))
                            BloodInventory.oNeg += n;

                        donationID = id.getSelectedItem().toString();
                        donationDate = date.getText();
                        donationBlood = bg;
                        donationUnits = units.getText();

                        msg.setText("Donation Recorded Successfully!");
                    }
                }
                catch(NumberFormatException ex)
                {
                    msg.setText("Enter valid units!");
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

    public static void main(String args[])
    {
        new BloodDonation();
    }
}