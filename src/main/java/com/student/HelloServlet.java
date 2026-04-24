package com.student;
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
  res.setContentType("text/html");
  PrintWriter out=res.getWriter();
  out.println("<h1>Student Records</h1>");
  try{
   Class.forName("com.mysql.cj.jdbc.Driver");
   Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","studentuser","student123");
   Statement st=con.createStatement();
   ResultSet rs=st.executeQuery("select * from students");
   out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>USN</th><th>Dept</th></tr>");
   while(rs.next()){
    out.println("<tr><td>"+rs.getInt(1)+"</td><td>"+rs.getString(2)+"</td><td>"+rs.getString(3)+"</td><td>"+rs.getString(4)+"</td></tr>");
   }
   out.println("</table>");
   con.close();
  }catch(Exception e){ out.println("DB Error: "+e.getMessage());}
 }
}
