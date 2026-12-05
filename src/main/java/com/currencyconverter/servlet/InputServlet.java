package com.currencyconverter.servlet;


import jakarta.servlet.ServletException;
import java.io.IOException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServlet;

public class InputServlet extends HttpServlet{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InputServlet() {}//instantioation exception
	
	@Override protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
		
		int amount = Integer.parseInt(req.getParameter("txtAmt"));
		String choice = req.getParameter("radCurrency");
		
		String pageUrl= switch(choice) {
		case "d" -> pageUrl = "dollar?txtAmt=" +amount;
		case "p" -> pageUrl="pound?txtAmt="+amount;
		default->"index.html";
		};
		
		res.sendRedirect(pageUrl);
	}
	
	
}
