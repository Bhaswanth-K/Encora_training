package com.example.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
public class SignupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        FileWriter fw = new FileWriter("users.txt", true);
        fw.write(email + ":" + password + "\n");
        fw.close();

        response.sendRedirect("/login");
    }
}