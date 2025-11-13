import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCUtil{

    private final String url = "jdbc:mysql://localhost:3306/trademyskill_db";
    private final String user = "root";
    private final String password = "raheem1122";

    public Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url,user,password);
    }
}