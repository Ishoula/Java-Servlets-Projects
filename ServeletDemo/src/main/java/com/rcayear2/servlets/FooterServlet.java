package com.rcayear2.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;

public class FooterServlet extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<footer style='background:#f1f1f1;padding:10px;text-align:center;margin-top:20px;'>");
        out.println("&copy; 2026 Calculator App. All rights reserved.");
        out.println("</footer>");
    }
}
