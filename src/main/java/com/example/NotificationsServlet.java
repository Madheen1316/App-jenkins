package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/notifications")
public class NotificationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("index.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("""
            <html>
            <head>
                <title>Notifications</title>
            </head>

            <body>

                <h1>Notifications</h1>

                <p>1. Your account login was successful.</p>

                <p>2. Your application was deployed successfully.</p>

                <p>3. Your Jenkins pipeline completed successfully.</p>

                <a href="dashboard">Back to Dashboard</a>

            </body>
            </html>
            """);
    }
}
