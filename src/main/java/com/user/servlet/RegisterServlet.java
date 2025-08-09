package com.user.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.user.dao.UserDAO;
import com.user.dto.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;


@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserDAO dao=new UserDAO();
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String name=request.getParameter("name");
		String course=request.getParameter("course");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		User u= new User(name, course, email, password);
		boolean isSaved=dao.saveUser(u);
		if(isSaved) {
			out.println("data saved");
		}
		else {
			out.println("error");
		}
	}

}
