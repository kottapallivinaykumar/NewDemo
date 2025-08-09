package com.user.servlet;

import java.io.IOException;
import java.util.List;

import com.user.dao.UserDAO;
import com.user.dto.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/View")
public class ViewUser extends HttpServlet {
	private static final long serialVersionUID = 1L;

	UserDAO dao=new UserDAO();
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<User> userlist=dao.getAllUser();
		request.setAttribute("allusers", userlist);
		
		RequestDispatcher rd=request.getRequestDispatcher("userlist.jsp");
		rd.forward(request, response);
	}

}
