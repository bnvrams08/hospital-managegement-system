package org.jsp;
import java.io.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/updateName")
public class UpdateForm extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html");
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        PrintWriter out = res.getWriter();
        int id = Integer.parseInt(req.getParameter("id"));
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM patient WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.println("<html><body>");
                out.println("<h2>Update Patient</h2>");
                out.println("<form action='update' method='post'>");
                out.println("ID: <input type='text' name='id' value='" + id + "' readonly><br><br>");
                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br><br>");
                out.println("Age: <input type='number' name='age' value='" + rs.getInt("age") + "'><br><br>");
                out.println("Gender: <input type='text' name='gender' value='" + rs.getString("gender") + "'><br><br>");
                out.println("Disease: <input type='text' name='disease' value='" + rs.getString("disease") + "'><br><br>");
                out.println("Phone: <input type='text' name='phone' value='" + rs.getString("phone") + "'><br><br>");
                out.println("<button type='submit'>Update</button>");
                out.println("</form>");
                out.println("<br><a href='home'>Home</a>");
                out.println("</body></html>");
            } else {
                out.println("Patient not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}