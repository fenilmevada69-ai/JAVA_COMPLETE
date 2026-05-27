package Database2.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Studentutil {
    private static final String URLNAME = "jdbc:mysql://localhost:3306/newdata";
    private static final String DRIVERCLASS = "com.mysql.cj.jdbc.Driver";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public static Connection getDatabase() {
        Connection conn=null;
        try {
            Class.forName(DRIVERCLASS);
            conn=DriverManager.getConnection(URLNAME,USERNAME,PASSWORD);
            if(conn!=null) {
                System.out.println("Your Connection Is Established And Your Object Is:"+conn);
            }
            else {
                System.out.println("Your Conn Is Not Eshtablished!!");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection conn = getDatabase();
    }
}