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
@WebServlet("/removePatient")
public class RemovePatient extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        int id = Integer.parseInt(req.getParameter("id"));
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM patient WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            PrintWriter out = res.getWriter();
            out.println("<html><body>");
            out.println("Patient Removed<br>");
            out.println("<buton><a href='home'>Home</a></button>");
            out.println("</body></html>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
