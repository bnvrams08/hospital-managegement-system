package org.jsp;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/findPatient")
public class FindPatient extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        res.setContentType("text/html");
        int id = Integer.parseInt(req.getParameter("id"));
        PrintWriter out = res.getWriter();
        out.println("<html><body>");
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM patient WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.println("ID: " + rs.getInt("id") + "<br>");
                out.println("Name: " + rs.getString("name") + "<br><br>");
                // ✅ UPDATE BUTTON
                out.println("<form action='updateName' method='get'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<button type='submit'>Update</button>");
                out.println("</form><br>");
                // ✅ DELETE BUTTON
                out.println("<form action='delete' method='get' "
                        + "onsubmit=\"return confirm('Are you sure?')\">");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<button type='submit'>Delete</button>");
                out.println("</form>");
            } else {
                out.println("Not Found");
            }
            out.println("<br><a href='home'><button>Home</button></a>");
            out.println("</body></html>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}