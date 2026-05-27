package DataBasePrac.util;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StudentUtil {
    private static final String URLNAME = "jdbc:mysql://localhost:3306/newdata";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVERCLASS = "com.mysql.cj.jdbc.Driver";

    public static Connection getDatabase() {
        Connection conn = null;
        try {
            Class.forName(DRIVERCLASS);
            conn = DriverManager.getConnection(URLNAME, USERNAME, PASSWORD);
            if(conn != null) {
                System.out.println("DB connected!");
            } else{
                System.out.println("DB not connected!");
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;
    }

    public static void main(String[] args) {
        StudentUtil util = new StudentUtil();
        Connection conn = util.getDatabase();
    }
}
