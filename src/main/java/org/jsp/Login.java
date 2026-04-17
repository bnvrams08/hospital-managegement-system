package org.jsp;
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/login")
public class Login extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String email    = req.getParameter("email");
        String password = req.getParameter("password");
        PrintWriter out = res.getWriter();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM staff WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String dbpass = rs.getString("password");
                if (password.equals(dbpass)) {
                    // Password OK — send OTP for 2FA
                    int otp = OtpUtil.generateOtp();
                    OtpUtil.sendOtpEmail(email, otp);
                    HttpSession session = req.getSession();
                    session.setAttribute("login_otp",      otp);
                    session.setAttribute("login_otp_time", System.currentTimeMillis());
                    session.setAttribute("login_email",    email);
                    res.sendRedirect("login-otp.html");
                } else {
                    out.println("<h1>Wrong Password</h1>");
                    req.getRequestDispatcher("login.html").include(req, res);
                }
            } else {
                out.println("<h1>User not found</h1>");
                req.getRequestDispatcher("login.html").include(req, res);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}