package com.rcayear2.servlets;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class DisplayResultServlet extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        RequestDispatcher header = req.getRequestDispatcher("/header");
        header.include(req,res);

        out.println("<main style='margin:20px;'>");
        String error = (String) req.getAttribute("error");
        if(error != null){
            out.println("<h2 style='color:red'>"+error+"</h2>");
        } else{
            String num1 = "", num2 = "", result = "", op="";
//            HttpSession session= req.getSession();
//            double num1 = (Double) session.getAttribute("num1");
//            double num2 = (Double)session.getAttribute("num2");
//            double result = (Double)session.getAttribute("result");
//            String op = (String)session.getAttribute("operation");
            Cookie[] cookies = req.getCookies();
            if(cookies !=null){
                for (Cookie cookie:cookies) {
                    switch(cookie.getName()){
                        case "fNum": num1 = cookie.getValue(); break;
                        case "sNum": num2 = cookie.getValue(); break;
                        case "sum": result = cookie.getValue(); break;
                    }
                }
            }

            out.println("<h2>Result:</h2>");
            out.println("<p>"+num1+" + "+" "+num2+" = <strong>"+result+"</strong></p>");
        }
        out.println("</main>");

        RequestDispatcher footer = req.getRequestDispatcher("/footer");
        footer.include(req,res);
    }
}