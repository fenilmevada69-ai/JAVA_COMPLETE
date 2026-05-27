package DataBase.util;
import java.sql.Connection;
import java.sql.DriverManager;

    public class DBConnection {


        private static final String URLNAME = "jdbc:mysql://localhost:3306/morning24";
        private static final String DRIVERCLASS = "com.mysql.cj.jdbc.Driver";
        private static final String USERNAME = "root";
        private static final String Password = "root";



        public static Connection getConnection() {



            Connection conn=null;

            try {
                Class.forName(DRIVERCLASS);

                conn=DriverManager.getConnection(URLNAME,USERNAME,Password);

                if(conn!=null)
                {

                    System.out.println("Your Connection Is Established And Your Object Is:"+conn);

                }
                else
                {

                    System.out.println("Your Conn Is Not Eshtablished!!");
                }

            }
            catch (Exception e)
            {

                e.printStackTrace();
            }

            return conn;


        }


        public static void main(String []args) {
            DBConnection.getConnection();
        }
    }