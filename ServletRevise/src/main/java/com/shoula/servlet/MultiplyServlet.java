package com.shoula.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MultiplyServlet extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		 // Include header
        RequestDispatcher header = req.getRequestDispatcher("/header");
        header.include(req, res);
		int num1=(Integer)req.getAttribute("fNum");
		int num2=(Integer)req.getAttribute("sNum");
		int oper=(Integer)req.getAttribute("operation");
		
		int product=num1*num2;
		PrintWriter out=res.getWriter();
		out.printf("%s x %s = %d",num1,num2,product);
		
		// Include footer
        RequestDispatcher footer = req.getRequestDispatcher("/footer");
        footer.include(req, res);
	}
}
