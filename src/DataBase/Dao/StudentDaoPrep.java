package DataBase.Dao;
import DataBase.Bean.StudentBean;
import DataBase.util.DBConnection;
import DataBase.Bean.StudentBean;
import DataBase2.bean.Studentbean;


import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentDaoPrep {
    public static int insertStudent(StudentBean sbean) {
        String insertQuery = "Insert into student(name,std,marks) values(?,?,?)";
        int rowsAffected = 0;
        PreparedStatement stmt = null;
        Connection conn = DBConnection.getConnection();
        if(conn != null) {

            try {
                stmt = conn.prepareStatement(insertQuery);
                stmt.setString(1,sbean.getName());
                stmt.setInt(2,sbean.getStd());
                stmt.setInt(3,sbean.getMarks());
                System.out.println(stmt);
                rowsAffected = stmt.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        } else {
            System.out.println("Db not connected!");
        }
        return rowsAffected;
    }

    public static int deleteStudent(int rno) {
        int rowsAffected = 0;
        String deleteQuery = "Delete from student Where no = ?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = null;
        if (conn != null) {
            try {
                stmt = conn.prepareStatement(deleteQuery);
                stmt.setInt(1,rno);
                System.out.println(stmt);
                rowsAffected = stmt.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB not connected");
        }
        return rowsAffected;
    }

    public static int updateStudent(StudentBean sbean, int roll) {
        String updateQuery = "Update student set name = ? where roll = ?";
        Connection conn = DBConnection.getConnection();
        if(conn != null) {

        } else {
            System.out.println("DB not connected!");
        }
        int rowsAffected = 0;
        return rowsAffected;
    }

    public static ArrayList<StudentBean> selectQuery() {
        String selectQuery = "select * from students";
        ResultSet rs = null;
        Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = null;
        StudentBean sbean = null;
        ArrayList<StudentBean> arr = new ArrayList<StudentBean>();
        if(conn != null) {
            try {
                stmt = conn.prepareStatement(selectQuery);
                rs = stmt.executeQuery();
                while(rs.next()) {
                    int roll = rs.getInt(1);
                    String name = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    sbean = new StudentBean(roll,name,std,marks);
                    arr.add(sbean);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB not Connected!");
        }
        return arr;
    }

    public static void main(String[] args) {
        //Insert
//        StudentDaoPrep dao = new StudentDaoPrep();
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter name: ");
//        String name = sc.nextLine();
//        System.out.print("Enter std: ");
//        int std = sc.nextInt();
//        System.out.print("Enter marks: ");
//        int marks = sc.nextInt();
//        int r = dao.insertStudent(new StudentBean(name,std,marks));
//        if(r > 0) {
//            System.out.println(r + "rows are affected");
//        } else {
//            System.out.println("No rows are affected");
//        }


        //Delete
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter roll: ");
//        int roll = sc.nextInt();
//        StudentDaoPrep dao = new StudentDaoPrep();
//        int r = dao.deleteStudent(roll);
//        if(r > 0) {
//            System.out.println(r + " rows affected");
//        } else {
//            System.out.println("No rows affected!");
//        }
    }
}