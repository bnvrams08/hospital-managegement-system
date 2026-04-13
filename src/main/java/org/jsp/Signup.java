package org.jsp;
import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/signup")
public class Signup extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        long number = Long.parseLong(req.getParameter("number"));
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // DB connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            // SQL query
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO staff VALUES (?, ?, ?, ?)");
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setLong(4, number);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                // ✅ REDIRECT TO LOGIN PAGE
                res.sendRedirect("login.html");
            } else {
                res.getWriter().println("Signup Failed");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error: " + e.getMessage());
        }
    }
}