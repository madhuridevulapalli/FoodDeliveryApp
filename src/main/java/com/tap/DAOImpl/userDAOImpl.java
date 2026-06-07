package com.tap.DAOImpl;

import java.util.ArrayList;

import java.util.List;

import com.tap.DAO.userDAO;
import com.tap.model.user;
import com.tap.util.DBconnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

public class userDAOImpl implements userDAO {
	private static final String INSERT_Query =
			"INSERT INTO user(username,password,email,address,role,createDate,lastloginDate) VALUES(?,?,?,?,?,?,?)";
	private static final String SELECT_Query="SELECT * FROM user where userId=?";
	private static final String UPDATE_Query="UPDATE user SET username=?, password=?, email=?, address=?, lastloginDate=? where userId=?"; 
	private static final String DELETE_Query="DELETE FROM user where userId=?";
	private static final String SELECT_All_Query="SELECT * FROM user";
	
	

	@Override
	public void adduser(user user) {	
		Connection con=DBconnection.getConnection();
		try {
			PreparedStatement stmt=con.prepareStatement(INSERT_Query);
			
			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());
			stmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			stmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			int i=stmt.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public user getuser(int userId) {

	    Connection con = DBconnection.getConnection();

	    try {

	        PreparedStatement stmt = con.prepareStatement(SELECT_Query);

	        stmt.setInt(1, userId);

	        ResultSet res = stmt.executeQuery();

	        while(res.next()) {

	            int id = res.getInt("userId");
	            String username = res.getString("username");
	            String password = res.getString("password");
	            String email = res.getString("email");
	            String address = res.getString("address");
	            String role = res.getString("role");

	            Timestamp createDate = res.getTimestamp("createDate");
	            Timestamp lastloginDate = res.getTimestamp("lastloginDate");

	            user u = new user(id, username, password,
	                    email, address, role,
	                    createDate, lastloginDate);

	            return u;
	        }

	    }
	    catch(SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}

	@Override
	public void updateuser(user user) {
		Connection con=DBconnection.getConnection();
		try {
			PreparedStatement stmt=con.prepareStatement(UPDATE_Query);
			
			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			stmt.setInt(6,user.getUserId());
			stmt.executeUpdate();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteuser(int userId) {
		Connection con = DBconnection.getConnection();

	    try {

	        PreparedStatement stmt = con.prepareStatement(DELETE_Query);

	        stmt.setInt(1, userId);
	        stmt.executeUpdate();
	    }
	    catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<user> getAllusers() {
		ArrayList<user> list=new ArrayList<user>();
		Connection con = DBconnection.getConnection();
		try {
			Statement stmt=con.createStatement();
			ResultSet res=stmt.executeQuery(SELECT_All_Query);
			while(res.next()) {

	            int id = res.getInt("userId");
	            String username = res.getString("username");
	            String password = res.getString("password");
	            String email = res.getString("email");
	            String address = res.getString("address");
	            String role = res.getString("role");

	            Timestamp createDate = res.getTimestamp("createDate");
	            Timestamp lastloginDate = res.getTimestamp("lastloginDate");

	            user u = new user(id, username, password,
	                    email, address, role,
	                    createDate, lastloginDate);
	            list.add(u);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

	@Override
	public int insert(user user) {

	    int result = 0;

	    try {

	        String sql =
	        "INSERT INTO user(username,password,email,address,role,createDate,lastloginDate) VALUES(?,?,?,?,?,?,?)";

	        Connection con = DBconnection.getConnection();

	        PreparedStatement pstmt =
	                con.prepareStatement(sql);

	        pstmt.setString(1, user.getUserName());
	        pstmt.setString(2, user.getPassword());
	        pstmt.setString(3, user.getEmail());
	        pstmt.setString(4, user.getAddress());
	        pstmt.setString(5, user.getRole());

	        pstmt.setTimestamp(6,
	                new Timestamp(System.currentTimeMillis()));

	        pstmt.setTimestamp(7,
	                new Timestamp(System.currentTimeMillis()));

	        System.out.println("Username = " + user.getUserName());
	        System.out.println("Password = " + user.getPassword());
	        System.out.println("Email = " + user.getEmail());
	        System.out.println("Address = " + user.getAddress());
	        System.out.println("Role = " + user.getRole());
	        result = pstmt.executeUpdate();

	        System.out.println("Rows Inserted = " + result);

	    }
	    catch(Exception e) {

	        System.out.println("Insert Failed");

	        e.printStackTrace();
	    }

	    return result;
	}
	public user login(String email, String password) {

	    user u = null;

	    try {

	        String sql = "SELECT * FROM user WHERE email=? AND password=?";

	        Connection con = DBconnection.getConnection();

	        PreparedStatement pstmt = con.prepareStatement(sql);

	        pstmt.setString(1, email);
	        pstmt.setString(2, password);

	        ResultSet rs = pstmt.executeQuery();

	        if(rs.next()) {

	            int id = rs.getInt("userId");
	            String username = rs.getString("username");
	            String pass = rs.getString("password");
	            String mail = rs.getString("email");
	            String address = rs.getString("address");
	            String role = rs.getString("role");

	            Timestamp createDate = rs.getTimestamp("createDate");
	            Timestamp lastloginDate = rs.getTimestamp("lastloginDate");

	            u = new user(
	                    id,
	                    username,
	                    pass,
	                    mail,
	                    address,
	                    role,
	                    createDate,
	                    lastloginDate);
	        }

	    }
	    catch(Exception e) {
	        e.printStackTrace();
	    }

	    return u;
	}
}