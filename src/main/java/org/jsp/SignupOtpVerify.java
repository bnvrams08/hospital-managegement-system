package org.jsp;
import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/signup-verify-otp")
public class SignupOtpVerify extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        PrintWriter out = res.getWriter();
        if (session == null) {
            res.sendRedirect("signup.html");
            return;
        }
        int    enteredOtp  = Integer.parseInt(req.getParameter("otp"));
        int    storedOtp   = (int)    session.getAttribute("signup_otp");
        long   otpTime     = (long)   session.getAttribute("signup_otp_time");
        String name        = (String) session.getAttribute("signup_name");
        String email       = (String) session.getAttribute("signup_email");
        String password    = (String) session.getAttribute("signup_password");
        long   number      = (long)   session.getAttribute("signup_number");
        // Check expiry (5 minutes = 300000 ms)
        if (System.currentTimeMillis() - otpTime > 300000) {
            out.println("<h2>OTP expired. <a href='signup.html'>Try again</a></h2>");
            return;
        }
        if (enteredOtp != storedOtp) {
            out.println("<h2>Invalid OTP. <a href='signup-otp.html'>Go back</a></h2>");
            return;
        }
        // OTP valid — insert user
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO staff VALUES (?, ?, ?, ?)");
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setLong(4, number);
            ps.executeUpdate();
            con.close();
            // Clear signup session data
            session.removeAttribute("signup_otp");
            session.removeAttribute("signup_otp_time");
            session.removeAttribute("signup_name");
            session.removeAttribute("signup_email");
            session.removeAttribute("signup_password");
            session.removeAttribute("signup_number");
            res.sendRedirect("login.html");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("DB Error: " + e.getMessage());
        }
    }
}