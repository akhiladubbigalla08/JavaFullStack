package JDBC.Basics;

import com.mysql.cj.protocol.Resultset;

import java.sql.*;

public class JD {
    private static final String url="jdbc:mysql://localhost:3306/sms2";
    private static final String userName="root";
    private static final String password="Akhila@0838";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        //retrieving
       Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection(url,userName,password);
      Statement st=con.createStatement();


    String query="select *from students";
        ResultSet rs= st.executeQuery(query);

       while(rs.next())
       {
            int id=rs.getInt("id");
            String name=rs.getString("name");
            String email=rs.getString("email");
            int marks=rs.getInt("marks");
            System.out.println(id);
            System.out.println(name);
            System.out.println(email);
            System.out.println(marks);
        }


        //iinserting
//        String query=String.format("insert into students (id,name,email,marks)values(%d,'%s','%s',%d)",2,"dheez","d",23);
//        int myRes=st.executeUpdate(query);
//        if(myRes>0){
//            System.out.println("success");
//        }
//        else{
//            System.out.println("fail");
//        }

        //updating
//        String query=String.format("update students set marks=%d where id=%d",90,2);
//        int Res=st.executeUpdate(query);
//        if(Res>0){
//            System.out.println("success");
//        }
//        else{
//            System.out.println("fail");
//        }

        //delete
//        String query=String.format("delete from  students where id=%d",2);
//        int Res=st.executeUpdate(query);
//        if(Res>0){
//            System.out.println("deleted");
//        }
//        else{
//            System.out.println("fail");
//        }
    }
}

