package com.shoula.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DivideServlet extends HttpServlet {

    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        PrintWriter out = res.getWriter();
        // Include header
        RequestDispatcher header = req.getRequestDispatcher("/header");
        header.include(req, res);

        try {
            int num1 = (Integer) req.getAttribute("fNum");
            int num2 = (Integer) req.getAttribute("sNum");
            int oper = (Integer) req.getAttribute("operation");

            // Attempt division — this will throw ArithmeticException if num2 == 0
            int quotient = num1 / num2;

            out.printf("%d ÷ %d = %d", num1, num2, quotient);

        } catch (ArithmeticException e) {
            out.println("Cannot divide by zero");
        }
        
     // Include footer
        RequestDispatcher footer = req.getRequestDispatcher("/footer");
        footer.include(req, res);
    }
}
