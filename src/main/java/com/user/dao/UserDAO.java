package com.user.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.user.dto.User;
import com.user.utl.DbConnection;

public class UserDAO {
	
	public boolean saveUser(User u) {
		
		String save="INSERT INTO user Values(?,?,?,?)";
		
		try(Connection con=DbConnection.getConnect();
				PreparedStatement ps=con.prepareStatement(save);
				)
		{
			ps.setString(1, u.getName());
			ps.setString(2, u.getCourses());
			ps.setString(3, u.getEmail());
			ps.setString(4, u.getPassword());
			
			int count=ps.executeUpdate();
			if(count>0) {
				return true;
			}
			else
				return false;
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return false;
		
	}
	
	public List<User> getAllUser(){
		List<User>list=new ArrayList<User>();
		String allemp="select * from user";
		
		try(Connection con=DbConnection.getConnect();
				PreparedStatement ps=con.prepareStatement(allemp);
				)
		
		{
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				User u=new User();
				u.setName(rs.getString(1));
				u.setCourses(rs.getString(2));
				u.setEmail(rs.getString(3));
				u.setPassword(rs.getString(4));
				list.add(u);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

}
