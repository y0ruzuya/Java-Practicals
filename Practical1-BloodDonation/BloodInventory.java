import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BloodInventory extends JFrame implements ActionListener
{
    JLabel stock[];

    JButton refresh,back;

    static int aPos = 15, aNeg = 10;
    static int bPos = 12, bNeg = 8;
    static int abPos = 6, abNeg = 4;
    static int oPos = 18, oNeg = 10;

    BloodInventory()
    {
        setTitle("Blood Inventory");
        setSize(520,280);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230,240,255));

        JLabel header = new JLabel("Blood Inventory",JLabel.CENTER);
        header.setBounds(0,0,520,45);
        header.setOpaque(true);
        header.setBackground(Color.RED);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial",Font.BOLD,20));
        add(header);

        stock = new JLabel[8];

        int x = 100;
        int y = 65;

        for(int i = 0; i < 8; i++)
        {
            stock[i] = new JLabel("",JLabel.CENTER);
            stock[i].setBounds(x,y,90,40);
            stock[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            add(stock[i]);

            x = x + 100;

            if(i == 3)
            {
                x = 100;
                y = 115;
            }
        }

        JLabel img = new JLabel(new ImageIcon("inventory.png"));
        img.setBounds(15,75,70,100);
        add(img);

        refresh = new JButton("Refresh");
        refresh.setBounds(170,180,100,35);
        add(refresh);

        back = new JButton("Back");
        back.setBounds(285,180,100,35);
        add(back);

        refresh.addActionListener(this);
        back.addActionListener(this);

        updateStock();

        setVisible(true);
    }

    void updateStock()
    {
        stock[0].setText("A+ " + aPos + " Units");
        stock[1].setText("A- " + aNeg + " Units");
        stock[2].setText("B+ " + bPos + " Units");
        stock[3].setText("B- " + bNeg + " Units");
        stock[4].setText("AB+ " + abPos + " Units");
        stock[5].setText("AB- " + abNeg + " Units");
        stock[6].setText("O+ " + oPos + " Units");
        stock[7].setText("O- " + oNeg + " Units");
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == refresh)
        {
            updateStock();
        }

        else if(e.getSource() == back)
        {
            new Dashboard();
            this.dispose();
        }
    }

    public static void main(String args[])
    {
        new BloodInventory();
    }
}