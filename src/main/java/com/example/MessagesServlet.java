package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/messages")
public class MessagesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("index.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("<html>");
        response.getWriter().println("<head><title>Messages</title></head>");
        response.getWriter().println("<body>");

        response.getWriter().println("<h1>Welcome " + username + "!</h1>");
        response.getWriter().println("<h2>Your Messages</h2>");

        response.getWriter().println("<p>Message 1: Welcome to our application!</p>");
        response.getWriter().println("<p>Message 2: Jenkins deployment successful.</p>");
        response.getWriter().println("<p>Message 3: Your application is running on Tomcat.</p>");

        response.getWriter().println("<br><a href='logout'>Logout</a>");

        response.getWriter().println("</body>");
        response.getWriter().println("</html>");
    }
}
