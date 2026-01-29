package com.rcayear2.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

public class HeaderServlet extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<header style='background:#007bff;padding:15px;color:white;text-align:center;'>");
        out.println("<h1>Calculator App</h1>");
        out.println("</header>");
    }
}
