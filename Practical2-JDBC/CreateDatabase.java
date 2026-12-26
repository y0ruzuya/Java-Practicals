import java.sql.*;

public class CreateDatabase
{
    public static void createTables(Connection con) throws SQLException
    {
        Statement st = con.createStatement();

        st.execute("CREATE TABLE IF NOT EXISTS users (" +
                   "username TEXT PRIMARY KEY, password TEXT NOT NULL)");

        st.execute("CREATE TABLE IF NOT EXISTS donor (" +
                   "donor_id TEXT PRIMARY KEY, " +
                   "name TEXT NOT NULL, age INTEGER NOT NULL, " +
                   "gender TEXT NOT NULL, phone TEXT NOT NULL, " +
                   "address TEXT, blood_group TEXT NOT NULL)");

        st.execute("CREATE TABLE IF NOT EXISTS donation (" +
                   "donation_no INTEGER PRIMARY KEY AUTOINCREMENT, " +
                   "donor_id TEXT NOT NULL, donation_date TEXT NOT NULL, " +
                   "blood_group TEXT NOT NULL, units INTEGER NOT NULL, " +
                   "FOREIGN KEY(donor_id) REFERENCES donor(donor_id))");

        st.execute("CREATE TABLE IF NOT EXISTS blood_request (" +
                   "request_no INTEGER PRIMARY KEY AUTOINCREMENT, " +
                   "hospital_name TEXT NOT NULL, blood_group TEXT NOT NULL, " +
                   "units INTEGER NOT NULL, request_date TEXT NOT NULL)");

        st.execute("CREATE TABLE IF NOT EXISTS inventory (" +
                   "blood_group TEXT PRIMARY KEY, units INTEGER NOT NULL)");

        st.execute("INSERT OR IGNORE INTO users VALUES ('admin', '1234')");

        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        int units[] = {15, 10, 12, 8, 6, 4, 18, 10};

        for(int i = 0; i < groups.length; i++)
        {
            PreparedStatement ps = con.prepareStatement(
                "INSERT OR IGNORE INTO inventory VALUES (?, ?)");
            ps.setString(1, groups[i]);
            ps.setInt(2, units[i]);
            ps.executeUpdate();
            ps.close();
        }

        st.close();
    }

    public static void main(String args[])
    {
        try
        {
            Connection con = DBConnection.getConnection();
            createTables(con);
            con.close();

            System.out.println("Database and tables created successfully.");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
