import java.sql.*;
import java.util.Scanner;

public class SimpleCRUD
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS crud_donor (" +
                       "id INTEGER PRIMARY KEY, name TEXT NOT NULL, " +
                       "blood_group TEXT NOT NULL)");

            int choice = 0;

            while(choice != 5)
            {
                System.out.println("\n1. Insert  2. View  3. Update  4. Delete  5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if(choice == 1)
                {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter blood group: ");
                    String blood = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO crud_donor VALUES (?, ?, ?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, blood);
                    ps.executeUpdate();
                    ps.close();

                    System.out.println("Record inserted.");
                }
                else if(choice == 2)
                {
                    ResultSet rs = st.executeQuery("SELECT * FROM crud_donor");

                    while(rs.next())
                    {
                        System.out.println(rs.getInt("id") + "  " +
                                           rs.getString("name") + "  " +
                                           rs.getString("blood_group"));
                    }
                    rs.close();
                }
                else if(choice == 3)
                {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter new blood group: ");
                    String blood = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE crud_donor SET name = ?, blood_group = ? WHERE id = ?");
                    ps.setString(1, name);
                    ps.setString(2, blood);
                    ps.setInt(3, id);

                    int rows = ps.executeUpdate();
                    ps.close();

                    if(rows > 0)
                        System.out.println("Record updated.");
                    else
                        System.out.println("Record not found.");
                }
                else if(choice == 4)
                {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM crud_donor WHERE id = ?");
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    ps.close();

                    if(rows > 0)
                        System.out.println("Record deleted.");
                    else
                        System.out.println("Record not found.");
                }
                else if(choice == 5)
                {
                    System.out.println("Program ended.");
                }
                else
                {
                    System.out.println("Invalid choice.");
                }
            }

            st.close();
            con.close();
        }
        catch(Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
