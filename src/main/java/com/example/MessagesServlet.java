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

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("""
            <html>
            <head>
                <title>Messages</title>
            </head>

            <body>

                <h1>Your Messages</h1>

                <p>Message 1: Welcome to our application!</p>

                <p>Message 2: Jenkins deployment successful.</p>

                <p>Message 3: Your application is running on Tomcat.</p>

                <a href="dashboard">Back to Dashboard</a>

            </body>
            </html>
            """);
    }
}
