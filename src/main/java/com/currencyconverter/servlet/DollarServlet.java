package com.currencyconverter.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import java.io.IOException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;
import java.io.PrintWriter;
@WebServlet("/dollar")
public class DollarServlet extends HttpServlet{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DollarServlet() {}
	
	@Override protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		int amount = Integer.parseInt(req.getParameter("txtAmt"));
		
		int ans = amount / 94;
		
		out.println("<h1>"+amount+"ruppees in dollars "+ans+" </h1>");
		
	}
}
