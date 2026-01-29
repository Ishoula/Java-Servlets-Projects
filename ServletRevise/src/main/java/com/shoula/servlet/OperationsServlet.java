package com.shoula.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class OperationsServlet extends HttpServlet {
	
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String fNum=req.getParameter("num1");
		String sNum=req.getParameter("num2");
		String operation=req.getParameter("operation");
		
		int num1=Integer.parseInt(fNum);
		int num2=Integer.parseInt(sNum);
		int oper=Integer.parseInt(operation);
		
		req.setAttribute("fNum",num1);
		req.setAttribute("sNum", num2);
		req.setAttribute("operation", oper);
		RequestDispatcher rd;
		if(oper==1) {
			rd=req.getRequestDispatcher("add");
			rd.forward(req, res);
		}else if(oper==2) {
			rd=req.getRequestDispatcher("subtract");
			rd.forward(req, res);
		}else if(oper==3) {
			rd=req.getRequestDispatcher("multipy");
			rd.forward(req, res);
		}else {
			rd=req.getRequestDispatcher("divide");
			rd.forward(req, res);
		}
	}
}
