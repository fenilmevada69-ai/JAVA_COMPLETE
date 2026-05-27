package DataBase2.dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

import DataBase2.bean.Studentbean;
import Database2.util.Studentutil;


public class Studentdao {

    //insert
    public int insertQuery(Studentbean sbean) {
        String insertQuery = "INSERT INTO student (name,std,marks) VALUES('" + sbean.getName() + "'," + sbean.getStd() + "," + sbean.getMarks() + ")";
        System.out.println("insert Query: " + insertQuery);
        int rowsAffected = 0;
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        if(conn !=null) {
            try {
                stmt = conn.createStatement();
                rowsAffected = stmt.executeUpdate(insertQuery);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("StudentDao---insertStudent() Db not connected : " + conn);
        }
        return rowsAffected;
    }
    //update
    public int updateQuery(Studentbean sbean, int roll) {
        String updateQuery = "Update student SET " +
                "marks = " + sbean.getMarks() + "," +
                "    name = '" + sbean.getName() + "'," +
                "    std = " + sbean.getStd() +
                " Where roll = " + roll;
        int rowsAffected = 0;
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rowsAffected = stmt.executeUpdate(updateQuery);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB is not conneceted!");
        }
        return rowsAffected;
    }
    //delete
    public int deleteQuery(int roll) {
        String deleteQuery = "delete from student " +
                "where roll = " + roll;

        int rowsAffected = 0;
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rowsAffected = stmt.executeUpdate(deleteQuery);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB is not conected!");
        }
        return rowsAffected;
    }
    //select
    public ArrayList<Studentbean> selectQuery() {
        String selectQuery = "select * from student";
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        ResultSet rs = null;
        Studentbean s = null;
        ArrayList<Studentbean> list = new ArrayList<Studentbean>();
        if(conn!= null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(selectQuery);
                while(rs.next()) {
                    int roll = rs.getInt(1);
                    String name = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    s = new Studentbean(roll, name, std, marks);
                    list.add(s);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("DB is not conncted");
        }
        return list;
    }
    //getByName
    public Studentbean getByName(String name) {
        Studentbean sbean = null;
        String getByNameQuery = "SELECT * FROM student WHERE name LIKE '%" + name + "%'";
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        ResultSet rs = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(getByNameQuery);
                while(rs.next()) {
                    int roll = rs.getInt(1);
                    String getname = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    sbean = new Studentbean(roll, name, std, marks);
                }
            } catch (SQLException e) {
                throw    new RuntimeException(e);
            }
        } else {
            System.out.println("DB not connceted!");
        }
        return sbean;
    }
    //getByName
    public Studentbean getByRoll(int roll) {
        Studentbean sbean = null;
        String getByNameQuery = "SELECT * FROM student WHERE roll LIKE '%" + roll + "%'";
        Connection conn = Studentutil.getDatabase();
        Statement stmt = null;
        ResultSet rs = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(getByNameQuery);
                while(rs.next()) {
                    int rollget = rs.getInt(1);
                    String getname = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    sbean = new Studentbean(rollget, getname, std, marks);
                }
            } catch (SQLException e) {
                throw    new RuntimeException(e);
            }
        } else {
            System.out.println("DB not connceted!");
        }
        return sbean;
    }
    //sorting
    public ArrayList<Studentbean> sorting() {
        String sortingQuery = "select * from student order by roll desc";
        Connection conn = Studentutil.getDatabase();
        ArrayList<Studentbean> list = new ArrayList<Studentbean>();
        ResultSet rs = null;
        Statement stmt = null;
        Studentbean sbean = null;
        if(conn != null) {
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(sortingQuery);
                while(rs.next()) {
                    int roll = rs.getInt(1);
                    String name = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);
                    sbean = new Studentbean(roll, name, std, marks);
                    list.add(sbean);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else{
            System.out.println("DB not connected!");
        }
        return list;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //insert
//        System.out.print("Enter name: ");
//        String name = sc.nextLine();
//        System.out.print("Enter std: ");
//        int std = sc.nextInt();
//        System.out.print("Enter marks: ");
//        int marks = sc.nextInt();
//        Studentbean sbean = new Studentbean(name, std, marks);
//        Studentdao dao1 = new Studentdao();
//        int r = dao1.insertQuery(sbean);
//        if (r > 0) System.out.println(r + " rows are affected!");
//        else System.out.println("No rows are affected!");
//        sc.close();

        //update
//        Studentdao dao = new Studentdao();
//        String name = "newName";
//        Studentbean sbean = new Studentbean(name, 1, 190);
//        int r = dao.updateQuery(sbean, 1);
//        if(r>0) System.out.println("Your Query is updated succefully!");
//        else System.out.println("Your Query is not updated succeessfully!");



        //delete
//        Studentdao dao = new Studentdao();
//        int r = dao.deleteQuery(1);
//        if (r > 0) System.out.println("Your Query is deleted succefully!");
//        else System.out.println("Your Query is not deleted succeessfully!");


        //select
//        Studentdao dao = new Studentdao();
//        ArrayList<Studentbean> arr = new ArrayList<Studentbean>();
//        arr = dao.selectQuery();
//        for(Studentbean val : arr) {
//            System.out.println(val.getRno() + " " + val.getName() + " " + val.getStd() + " " + val.getMarks());
//        }



        //getByName
//        Studentdao dao = new Studentdao();
//        Studentbean sbean = null;
//        System.out.print("Enter name to show: ");
//        String name = sc.nextLine();
//        sbean = new Studentbean(dao.getByName(name));
//        if (sbean == null) {
//            System.out.println("Student not found");
//        } else {
//            System.out.println(sbean.getRno() + " " + sbean.getName() + " " + sbean.getStd() + " " + sbean.getMarks());
//        }




        //getByRoll
//        Studentdao dao = new Studentdao();
//        Studentbean sbean = null;
//        System.out.print("Enter rollNo to show: ");
//        int roll = sc.nextInt();
//        sbean = new Studentbean(dao.getByRoll(roll));
//        if (sbean == null) {
//            System.out.println("Student not found");
//        } else {
//            System.out.println(sbean.getRno() + " " + sbean.getName() + " " + sbean.getStd() + " " + sbean.getMarks());
//        }




        //sorting
//        Studentdao dao = new Studentdao();
//        ArrayList<Studentbean> list = new ArrayList<Studentbean>();
//        list = dao.sorting();
//        for(Studentbean val : list) {
//            System.out.println(val.getRno() + " " + val.getName() + " " + val.getStd() + " " + val.getMarks());
//        }
        sc.close();
    }
}