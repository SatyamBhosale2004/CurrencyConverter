package com.currencyconverter.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;

@WebServlet("/pound")
public class PoundServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PoundServlet() {}
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		int amount = Integer.parseInt(req.getParameter("txtAmt"));
		int ans = amount / 80;
		out.println("<h1>" +amount+" in pound is "+ans+" </h1>");
	}
}
