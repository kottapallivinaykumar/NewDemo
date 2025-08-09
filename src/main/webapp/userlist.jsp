<%@page import="com.user.dto.User"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">

		<thead>
			<tr>
				<th>name</th>
				<th>course</th>
				<th>email</th>
				<th>password</th>
				<th>Action</th>
				
			</tr>

		</thead>
		
		<%
		List<User> list=(List)request.getAttribute("allusers");
		for(User u:list){
		%>
		   <tbody>
            <tr>
                <td> <%= u.getName()%></td>
                <td><%= u.getCourses() %></td>
                <td><%= u.getEmail() %></td>
                <td><%= u.getPassword()%></td>
              <td><a href="Edit-Form.jsp?email=<%=u.getEmail()%>">Edit</a> 
                  <a href="Delete?email=<%=u.getEmail()%>">Delete</a> </td>
            </tr>
            
 
            
            </tbody>
<%
        } 
%>
		
		

	</table>

</body>
</html>