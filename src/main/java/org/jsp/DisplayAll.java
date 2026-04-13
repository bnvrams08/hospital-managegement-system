package org.jsp;
import java.io.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/displayAll")
public class DisplayAll extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        // ✅ SESSION CHECK
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        // ✅ CONTENT TYPE
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital",
                    "root", "root");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patient");
            // ✅ HTML START
            out.println("<html>");
            out.println("<head>");
            out.println("<title>All Patients</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h2>All Patients</h2>");
            // ✅ TABLE
            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Age</th>");
            out.println("<th>Gender</th>");
            out.println("<th>Disease</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");
            while (rs.next()) {
                int id = rs.getInt("id");
                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getInt("age") + "</td>");
                out.println("<td>" + rs.getString("gender") + "</td>");
                out.println("<td>" + rs.getString("disease") + "</td>");
                out.println("<td>" + rs.getString("phone") + "</td>");
                // ✅ BUTTONS COLUMN
                out.println("<td>");
                // 🔵 UPDATE BUTTON
                out.println("<form action='updateName' method='get' style='display:inline;'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<button type='submit' "
                        + "style='background-color:green;color:white;'>Update</button>");
                out.println("</form>");
                out.println("&nbsp;");
                // 🔴 DELETE BUTTON
                out.println("<form action='delete' method='get' style='display:inline;' "
                        + "onsubmit=\"return confirm('Are you sure?')\">");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<button type='submit' "
                        + "style='background-color:red;color:white;'>Delete</button>");
                out.println("</form>");
                out.println("</td>");
                out.println("</tr>");
            }
            out.println("</table>");
            // ✅ NAVIGATION BUTTONS
            out.println("<br><br>");
            out.println("<a href='home'><button>Home</button></a>");
            out.println("&nbsp;");
            out.println("<a href='logout'><button>Logout</button></a>");
            // ✅ HTML END
            out.println("</body>");
            out.println("</html>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}