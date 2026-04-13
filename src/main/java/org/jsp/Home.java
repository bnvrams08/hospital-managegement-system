package org.jsp;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/home")
public class Home extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        PrintWriter out = res.getWriter();
        out.println("<h1>Home Page</h1>");
        out.println("<a href='addPatient.html'><button>Add Patient</button></a><br><br>");
        out.println("<a href='removePatient.html'><button>Remove Patient</button></a><br><br>");
        out.println("<a href='findPatient.html'><button>Find Patient</button></a><br><br>");
        out.println("<a href='displayAll'><button>Display All</button></a><br><br>");
        out.println("<a href='logout'><button>Logout</button></a>");
    }
}
