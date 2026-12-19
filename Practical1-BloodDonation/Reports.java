import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Reports extends JFrame implements ActionListener
{
    JRadioButton donor,donation,request,inventory;

    ButtonGroup group;

    JButton generate,back;

    JLabel result;

    Reports()
    {
        setTitle("Reports");
        setSize(600,350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230,240,255));

        JLabel header = new JLabel("Reports",JLabel.CENTER);
        header.setBounds(0,0,600,40);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial",Font.BOLD,20));
        add(header);

        JLabel l1 = new JLabel("Select Report:");
        l1.setBounds(20,55,120,25);
        add(l1);

        donor = new JRadioButton("Donor Report");
        donation = new JRadioButton("Donation Report");
        request = new JRadioButton("Request Report");
        inventory = new JRadioButton("Inventory Report");

        donor.setBounds(20,85,140,25);
        donation.setBounds(20,115,140,25);
        request.setBounds(20,145,140,25);
        inventory.setBounds(20,175,140,25);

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
        result.setBounds(175,65,280,140);
        add(result);

        JLabel img = new JLabel(new ImageIcon("reports.png"));
        img.setBounds(475,65,80,90);
        add(img);

        generate = new JButton("Generate Report");
        generate.setBounds(175,220,150,35);
        add(generate);

        back = new JButton("Back");
        back.setBounds(340,220,100,35);
        add(back);

        generate.addActionListener(this);
        back.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == generate)
        {
            if(donor.isSelected())
            {
                if(DonorRegistration.donorName == null)
                {
                    result.setText("No donor registered yet.");
                }
                else
                {
                    result.setText("<html>Donor ID: " +
                    DonorRegistration.donorID +
                    "<br>Name: " + DonorRegistration.donorName +
                    "<br>Age: " + DonorRegistration.donorAge +
                    "<br>Gender: " + DonorRegistration.donorGender +
                    "<br>Blood Group: " + DonorRegistration.donorBlood +
                    "<br>Phone: " + DonorRegistration.donorPhone +
                    "</html>");
                }
            }

            else if(donation.isSelected())
            {
                if(BloodDonation.donationID == null)
                {
                    result.setText("No donation recorded yet.");
                }
                else
                {
                    result.setText("<html>Donor ID: " +
                    BloodDonation.donationID +
                    "<br>Date: " + BloodDonation.donationDate +
                    "<br>Blood Group: " + BloodDonation.donationBlood +
                    "<br>Units Donated: " + BloodDonation.donationUnits +
                    "</html>");
                }
            }

            else if(request.isSelected())
            {
                if(BloodRequest.hospitalName == null)
                {
                    result.setText("No request registered yet.");
                }
                else
                {
                    result.setText("<html>Hospital: " +
                    BloodRequest.hospitalName +
                    "<br>Blood Group: " + BloodRequest.requestBlood +
                    "<br>Units: " + BloodRequest.requestUnits +
                    "<br>Date: " + BloodRequest.requestDate +
                    "</html>");
                }
            }

            else if(inventory.isSelected())
            {
                result.setText("<html>Blood Inventory:" +
                    "<br>A+: " + BloodInventory.aPos +
                    "<br>A-: " + BloodInventory.aNeg +
                    "<br>B+: " + BloodInventory.bPos +
                    "<br>B-: " + BloodInventory.bNeg +
                    "<br>AB+: " + BloodInventory.abPos +
                    "<br>AB-: " + BloodInventory.abNeg +
                    "<br>O+: " + BloodInventory.oPos +
                    "<br>O-: " + BloodInventory.oNeg +
                    "</html>");
            }
        }

        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }

    public static void main(String args[])
    {
        new Reports();
    }
}