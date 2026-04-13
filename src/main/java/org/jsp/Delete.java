package org.jsp;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/delete")
public class Delete extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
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
            res.sendRedirect("displayAll");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
