package com.example.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        BufferedReader br = new BufferedReader(new FileReader("users.txt"));
        String line;
        boolean valid = false;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(":");
            if (parts[0].equals(email) && parts[1].equals(password)) {
                valid = true;
                break;
            }
        }
        br.close();

        if (valid) {
            HttpSession session = request.getSession();
            session.setAttribute("user", email);
            response.sendRedirect("/welcome");
        } else {
            response.sendRedirect("/error");
        }
    }
}