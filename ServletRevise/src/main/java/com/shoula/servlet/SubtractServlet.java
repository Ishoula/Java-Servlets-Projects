package com.shoula.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SubtractServlet extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		 // Include header
        RequestDispatcher header = req.getRequestDispatcher("/header");
        header.include(req, res);
		int num1=(Integer)req.getAttribute("fNum");
		int num2=(Integer)req.getAttribute("sNum");
		int oper=(Integer)req.getAttribute("operation");
		
		int diff=num1-num2;
		PrintWriter out=res.getWriter();
		out.printf("%s - %s = %d",num1,num2,diff);
		
		// Include footer
        RequestDispatcher footer = req.getRequestDispatcher("/footer");
        footer.include(req, res);
	}
}
