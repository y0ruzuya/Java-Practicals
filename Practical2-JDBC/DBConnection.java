import java.sql.*;

public class DBConnection
{
    static final String URL = "jdbc:sqlite:bloodbank.db";

    public static Connection getConnection() throws Exception
    {
        Class.forName("org.sqlite.JDBC");

        Connection con = DriverManager.getConnection(URL);

        Statement st = con.createStatement();
        st.execute("PRAGMA foreign_keys = ON");
        st.close();

        CreateDatabase.createTables(con);

        return con;
    }
}
