package org.jsp;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/addPatient")
public class AddPatient extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        String gender = req.getParameter("gender");
        String disease = req.getParameter("disease");
        String phone = req.getParameter("phone");
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO patient(name, age, gender, disease, phone) VALUES(?,?,?,?,?)");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, disease);
            ps.setString(5, phone);
            ps.executeUpdate();
            PrintWriter out = res.getWriter();
            out.println("<html><body>");
            out.println("<h3>Patient Added Successfully</h3>");
            out.println("<button><a href='home'>Home</a></button>");
            out.println("</body></html>");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}