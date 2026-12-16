package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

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

        response.getWriter().println("""
            <html>
            <head>
                <title>My Profile</title>
            </head>

            <body>

                <h1>My Profile</h1>

                <h3>User Information</h3>

                <p>Username: """ + username + """
                </p>

                <p>Account Status: Active</p>

                <p>Role: Administrator</p>

                <a href="dashboard">Back to Dashboard</a>

            </body>
            </html>
            """);
    }
}
