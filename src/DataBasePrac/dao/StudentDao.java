package DataBasePrac.dao;

import DataBase.Bean.StudentBean;
import DataBasePrac.util.StudentUtil;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentDao {
    public static int insertQuery(StudentBean sbean) {
        String insertquery = "Insert into student (name, std, marks) values ('" + sbean.getName() +"'," + sbean.getStd() + "," + sbean.getMarks() + ")";
        System.out.println("Insert query: " + insertquery);
        int rowsAffected = 0;
        Connection conn = StudentUtil.getDatabase();
        Statement stmt = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rowsAffected = stmt.executeUpdate(insertquery);
                System.out.println("Db is: " + conn);
            } catch(Exception e) {
                System.out.println("Some Exception");
            }
        } else {
            System.out.println("DB not connected!");
        }
        return rowsAffected;
    }

    public static int updateQuery(StudentBean sbean, int roll) {
        String updateQuery = "Update student SET " +
                "marks = " + sbean.getMarks() + "," +
                "    name = '" + sbean.getName() + "'," +
                "    std = " + sbean.getStd() +
                " Where roll = " + roll;
        int rowsAffected = 0;

        Statement stmt = null;
        Connection conn = StudentUtil.getDatabase();
        if(conn!=null) {
            try {
                stmt = conn.createStatement();
                rowsAffected = stmt.executeUpdate(updateQuery);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB not connected!");
        }
        return rowsAffected;
    }

    public static int deleteQuery(int roll) throws SQLException {
        String deleteQuery = "delete from student " +
                "where roll = " + roll;
        Connection conn = StudentUtil.getDatabase();
        Statement stmt = null;
        int rowsAffected = 0;
        if(conn != null) {
               stmt = conn.createStatement();
               rowsAffected = stmt.executeUpdate(deleteQuery);
        } else {
            System.out.println("DB not connecetd!");
        }
        return rowsAffected;
    }

    public static ArrayList<StudentBean> selectQuery() {
        String selectQuery = "select * from student";
        Connection conn = StudentUtil.getDatabase();
        ResultSet rs = null;
        Statement stmt = null;
        ArrayList<StudentBean> arr = new ArrayList<StudentBean>();
        if(conn!=null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(selectQuery);
                while(rs.next()) {
                    int roll = rs.getInt(1);
                    String name = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    StudentBean obj = new StudentBean(roll,name,std,marks);
                    arr.add(obj);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB is conneceted!");
        }
        return arr;
    }

    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        ArrayList<StudentBean> arr = new ArrayList<StudentBean>();
        arr = dao.selectQuery();
        for(StudentBean val : arr) {
            System.out.println(val.getName() + " " + val.getMarks() + " " + val.getStd() + " " + val.getRno());
        }
    }
}
