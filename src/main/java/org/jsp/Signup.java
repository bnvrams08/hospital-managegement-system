package org.jsp;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/signup")
public class Signup extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String name     = req.getParameter("name");
        String email    = req.getParameter("email");
        String password = req.getParameter("password");
        long   number   = Long.parseLong(req.getParameter("number"));
        try {
            // Generate OTP and store everything in session
            int otp = OtpUtil.generateOtp();
            OtpUtil.sendOtpEmail(email, otp);
            HttpSession session = req.getSession();
            session.setAttribute("signup_otp",      otp);
            session.setAttribute("signup_otp_time", System.currentTimeMillis());
            session.setAttribute("signup_name",     name);
            session.setAttribute("signup_email",    email);
            session.setAttribute("signup_password", password);
            session.setAttribute("signup_number",   number);
            res.sendRedirect("signup-otp.html");
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error sending OTP: " + e.getMessage());
        }
    }
}