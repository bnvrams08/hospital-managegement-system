package org.jsp;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/login-verify-otp")
public class LoginOtpVerify extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        PrintWriter out = res.getWriter();
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        int  enteredOtp = Integer.parseInt(req.getParameter("otp"));
        int  storedOtp  = (int)    session.getAttribute("login_otp");
        long otpTime    = (long)   session.getAttribute("login_otp_time");
        String email    = (String) session.getAttribute("login_email");
        if (System.currentTimeMillis() - otpTime > 300000) {
            out.println("<h2>OTP expired. <a href='login.html'>Login again</a></h2>");
            return;
        }
        if (enteredOtp != storedOtp) {
            out.println("<h2>Invalid OTP. <a href='login-otp.html'>Try again</a></h2>");
            return;
        }
        // All good — establish authenticated session
        session.removeAttribute("login_otp");
        session.removeAttribute("login_otp_time");
        session.removeAttribute("login_email");
        session.setAttribute("user", email);
        res.sendRedirect("home");
    }
}