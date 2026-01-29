package com.rcayear2.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SumServlet extends HttpServlet{
	
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	
//		HttpSession session= req.getSession();
		
		
	String num1 = req.getParameter("num1");
    String num2 = req.getParameter("num2");
    String operation = req.getParameter("operation");
    PrintWriter out=res.getWriter();
  
    int n1 = Integer.parseInt(num1);
    int n2 = Integer.parseInt(num2);
    int sum = n1 + n2; 
    
    ServletConfig conf= getServletConfig();
    String servletDescription=conf.getInitParameter("servletDescription");
    
    ServletContext cnxt=getServletContext();
    String appName=cnxt.getInitParameter("appName");
//    session.setAttribute("fNum", n1);
//    session.setAttribute("sNum", n2);
//    session.setAttribute("sum", sum);
//    session.setAttribute("operation", operation);
    
    Cookie c1 = new Cookie("num1", n1 + "");
    Cookie c2 = new Cookie("num2", n2 + "");
    Cookie c3 = new Cookie("sum", sum + "");

    res.addCookie(c1);
    res.addCookie(c2);
    res.addCookie(c3);
    
    res.sendRedirect("display");
    
		
	}
}

