package JDBC.Basics;



import com.mysql.cj.protocol.Resultset;

//import java.sql.*;
//
//    public class JDps {
//        private static final String url="jdbc:mysql://localhost:3306/sms2";
//        private static final String userName="root";
//        private static final String password="Akhila@0838";
//
//        public static void main(String[] args) throws ClassNotFoundException, SQLException {
//            //retrieving
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con= DriverManager.getConnection(url,userName,password);

//            String query="select * from students";
//            PreparedStatement ps=con.prepareStatement(query);
//
//            ResultSet rs= ps.executeQuery(query);
//
//            while(rs.next())
//            {
//                int id=rs.getInt("id");
//                String name=rs.getString("name");
//                String email=rs.getString("email");
//                int marks=rs.getInt("marks");
//                System.out.println(id);
//                System.out.println(name);
//                System.out.println(email);
//                System.out.println(marks);
//            }
//
//    }
//
//
//}



                //insert
//import java.sql.*;
//
//public class JDps {
//    private static final String url = "jdbc:mysql://localhost:3306/sms2";
//    private static final String userName = "root";
//    private static final String password = "Akhila@0838";
//
//    public static void main(String[] args) throws ClassNotFoundException, SQLException {
//
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        Connection con = DriverManager.getConnection(url, userName, password);
//
//        String query = "INSERT INTO students(id, name, email, marks) VALUES (?, ?, ?, ?)";
//
//        PreparedStatement ps = con.prepareStatement(query);
//
//        ps.setInt(1, 3);
//        ps.setString(2, "jhon");
//        ps.setString(3, "dsa@gmail.com");
//        ps.setInt(4, 45);
//
//        int rows = ps.executeUpdate();
//
//        if (rows > 0) {
//            System.out.println("Success");
//        } else {
//            System.out.println("Fail");
//        }
//
//        String selectQuery = "SELECT * FROM students";
//        PreparedStatement ps2 = con.prepareStatement(selectQuery);
//
//        ResultSet rs = ps2.executeQuery();
//
//        while (rs.next()) {
//            int id = rs.getInt("id");
//            String name = rs.getString("name");
//            String email = rs.getString("email");
//            int marks = rs.getInt("marks");
//
//            System.out.println(id);
//            System.out.println(name);
//            System.out.println(email);
//            System.out.println(marks);
//        }
//
//        rs.close();
//        ps.close();
//        ps2.close();
//        con.close();
//    }
//}





                    //update
//import java.sql.*;
//
//public class JDps {
//    private static final String url = "jdbc:mysql://localhost:3306/sms2";
//    private static final String userName = "root";
//    private static final String password = "Akhila@0838";
//
//    public static void main(String[] args) throws ClassNotFoundException, SQLException {
//
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        Connection con = DriverManager.getConnection(url, userName, password);
//
//        String query = "update students set marks=? where id=?";
//
//        PreparedStatement ps = con.prepareStatement(query);
//
//        ps.setInt(1, 35);
//        ps.setInt(2, 2);
//
//
//        int rows = ps.executeUpdate();
//
//        if (rows > 0) {
//            System.out.println("Success");
//        } else {
//            System.out.println("Fail");
//        }
//
//        String selectQuery = "SELECT * FROM students";
//        PreparedStatement ps2 = con.prepareStatement(selectQuery);
//
//        ResultSet rs = ps2.executeQuery();
//
//        while (rs.next()) {
//            int id = rs.getInt("id");
//            String name = rs.getString("name");
//            String email = rs.getString("email");
//            int marks = rs.getInt("marks");
//
//            System.out.println(id);
//            System.out.println(name);
//            System.out.println(email);
//            System.out.println(marks);
//        }
//
//        rs.close();
//        ps.close();
//        ps2.close();
//        con.close();
//    }
//}





            //delete

import java.sql.*;

public class JDps {
    private static final String url = "jdbc:mysql://localhost:3306/sms2";
    private static final String userName = "root";
    private static final String password = "Akhila@0838";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(url, userName, password);

        String query = "DELETE FROM students WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, 3); // delete student with id=3

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Record Deleted Successfully");
        } else {
            System.out.println("Record Not Found");
        }

        ps.close();
        con.close();
    }
}