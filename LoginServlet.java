package com.kce.servlet;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if(username.equalsIgnoreCase("admin@kce.ac.in")) {
        	RequestDispatcher rd = request.getRequestDispatcher("Admin.jsp");
        	rd.forward(request, response);

        } else {
        	HttpSession session = request.getSession();
        	String splitted[] = username.split("@");
        	session.setAttribute("username", splitted[0]);
        	RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
        	rd.forward(request, response);
        	
        }
    }
}