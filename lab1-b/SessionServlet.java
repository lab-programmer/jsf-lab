package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SessionServlet")
public class SessionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);

        // Display welcome page if logged in
        if (session != null && session.getAttribute("username") != null) {
            out.println("<html><head><title>Welcome</title></head><body>");
            out.println("<h2>Welcome " + session.getAttribute("username") + "</h2>");
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p>Creation Time: " +
                        new Date(session.getCreationTime()) + "</p>");
            out.println("<p>Last access Time: " +
                    new Date(session.getLastAccessedTime()) + "</p>");
            //out.println("<a href='SessionServlet?action=logout'>Logout</a>");
            out.println("</body></html>");
        } else {
            // Display login form
            out.println("<html><head><title>Login</title></head><body>");
            out.println("<h2>Login</h2>");
            out.println("<form action='SessionServlet' method='post'>");
            out.println("Username: <input type='text' name='username' required><br><br>");
            out.println("Password: <input type='password' name='password' required><br><br>");
            out.println("<input type='submit' value='Login'>");
            out.println("</form>");
            out.println("</body></html>");
        }
    }

    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

//        // Check login credentials
      //  if ("admin".equals(username) && "password".equals(password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", username);

            response.sendRedirect("SessionServlet");
   //     } //else {
//            response.setContentType("text/html;charset=UTF-8");
//            PrintWriter out = response.getWriter();
//
//            out.println("<html><body>");
//            out.println("<h3>Invalid username or password!</h3>");
//            out.println("<a href='SessionServlet'>Try Again</a>");
//            out.println("</body></html>");
//        }
    }
}
