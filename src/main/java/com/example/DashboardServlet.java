package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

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
                <title>User Dashboard</title>
                <style>
                    body {
                        font-family: Arial;
                        margin: 0;
                        background: #f4f6f9;
                    }
                    .header {
                        background: #202c45;
                        color: white;
                        padding: 20px;
                    }
                    .container {
                        padding: 30px;
                    }
                    .card {
                        background: white;
                        padding: 25px;
                        margin: 15px;
                        display: inline-block;
                        width: 200px;
                        border-radius: 10px;
                        box-shadow: 0 2px 8px #ccc;
                    }
                    a {
                        text-decoration: none;
                        color: #2563eb;
                    }
                </style>
            </head>

            <body>

                <div class="header">
                    <h1>User Dashboard</h1>
                    <p>Welcome """ + username + """
                    !</p>
                </div>

                <div class="container">

                    <div class="card">
                        <h2>Home</h2>
                        <p>Welcome to your dashboard.</p>
                        <a href="dashboard">Open Home</a>
                    </div>

                    <div class="card">
                        <h2>My Profile</h2>
                        <p>View your profile.</p>
                        <a href="profile">View Profile</a>
                    </div>

                    <div class="card">
                        <h2>Messages</h2>
                        <p>Check your messages.</p>
                        <a href="messages">View Messages</a>
                    </div>

                    <div class="card">
                        <h2>Notifications</h2>
                        <p>Check notifications.</p>
                        <a href="notifications">View Notifications</a>
                    </div>

                    <div class="card">
                        <h2>Logout</h2>
                        <p>Exit your account.</p>
                        <a href="logout">Logout</a>
                    </div>

                </div>

            </body>
            </html>
            """);
    }
}
