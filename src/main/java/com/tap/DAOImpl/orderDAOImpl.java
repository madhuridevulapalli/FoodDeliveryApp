package com.tap.DAOImpl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.orderDAO;
import com.tap.model.order;
import com.tap.util.DBconnection;
import java.sql.Timestamp;

public class orderDAOImpl implements orderDAO {
	private static final String INSERT_QUERY =
			"INSERT INTO `order`(userId,RestaurantId,orderDate,totalAmount,status,paymentMethod) VALUES(?,?,?,?,?,?)";
	private static final String SELECT_QUERY =
			"SELECT * FROM `order` WHERE orderId=?";
	private static final String UPDATE_QUERY =
			"UPDATE `order` SET totalAmount=?, status=?, paymentMethod=? WHERE orderId=?";
	private static final String DELETE_Query="DELETE FROM order where orderId=?";
	private static final String SELECT_ALL_QUERY =
			"SELECT * FROM `order`";
	
	
	
	
	

	@Override
	public int addorder(order order) {

	    int orderId = 0;

	    try {

	        Connection con = DBconnection.getConnection();

	        PreparedStatement stmt =
	                con.prepareStatement(
	                        INSERT_QUERY,
	                        Statement.RETURN_GENERATED_KEYS);

	        stmt.setInt(1, order.getUserId());

	        stmt.setInt(2, order.getRestaurantId());

	        stmt.setTimestamp(3,
	                new Timestamp(System.currentTimeMillis()));

	        stmt.setDouble(4, order.getTotalAmount());

	        stmt.setString(5, order.getStatus());

	        stmt.setString(6, order.getPaymentMethod());

	        stmt.executeUpdate();

	        ResultSet rs = stmt.getGeneratedKeys();

	        if(rs.next()) {

	            orderId = rs.getInt(1);
	        }

	    }
	    catch(Exception e) {

	        e.printStackTrace();
	    }

	    return orderId;
	}


	@Override
	public order getorder(int orderId) {
		Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(SELECT_QUERY);

            stmt.setInt(1, orderId);

            ResultSet res = stmt.executeQuery();

            if(res.next()) {

                int id = res.getInt("orderId");

                int userId = res.getInt("userId");

                int RestaurantId = res.getInt("RestaurantId");

                Timestamp orderDate =
                        res.getTimestamp("orderDate");

                double totalAmount =
                        res.getDouble("totalAmount");

                String status =
                        res.getString("status");

                String paymentMethod =
                        res.getString("paymentMethod");

                order o = new order(
                        id,
                        userId,
                        RestaurantId,
                        orderDate,
                        totalAmount,
                        status,
                        paymentMethod
                );

                return o;
            }

        }
        catch(SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

	@Override
	public void updateorder(order order) {
		Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(UPDATE_QUERY);

            stmt.setDouble(1,
                    order.getTotalAmount());

            stmt.setString(2,
                    order.getStatus());

            stmt.setString(3,
                    order.getPaymentMethod());

            stmt.setInt(4,
                    order.getOrderId());

            int i = stmt.executeUpdate();

            System.out.println(i + " Order Updated");

        }
        catch(SQLException e) {

            e.printStackTrace();
        }
    }


	@Override
	public void deleteorder(int orderId) {
		Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(DELETE_Query);

            stmt.setInt(1, orderId);

            int i = stmt.executeUpdate();

            System.out.println(i + " Order Deleted");

        }
        catch(SQLException e) {

            e.printStackTrace();
        }
    }


	@Override
	public List<order> getAllorder() {
		ArrayList<order> list =
                new ArrayList<order>();

        Connection con = DBconnection.getConnection();

        try {

            Statement stmt =
                    con.createStatement();

            ResultSet res =
                    stmt.executeQuery(SELECT_ALL_QUERY);

            while(res.next()) {

                int id = res.getInt("orderId");

                int userId = res.getInt("userId");

                int restaurantId =
                        res.getInt("restaurantId");

                Timestamp orderDate =
                        res.getTimestamp("orderDate");

                double totalAmount =
                        res.getDouble("totalAmount");

                String status =
                        res.getString("status");

                String paymentMethod =
                        res.getString("paymentMethod");

                order o = new order(
                        id,
                        userId,
                        restaurantId,
                        orderDate,
                        totalAmount,
                        status,
                        paymentMethod
                );

                list.add(o);
            }

        }
        catch(SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
	public List<order> getOrdersByUserId(int userId) {

	    List<order> list = new ArrayList<>();

	    try {

	        Connection con = DBconnection.getConnection();

	        String sql =
	                "SELECT * FROM `order` WHERE userId=?";

	        PreparedStatement pstmt =
	                con.prepareStatement(sql);

	        pstmt.setInt(1, userId);

	        ResultSet rs = pstmt.executeQuery();

	        while(rs.next()) {

	            order o = new order();

	            o.setOrderId(rs.getInt("orderId"));
	            o.setUserId(rs.getInt("userId"));
	            o.setRestaurantId(
	                    rs.getInt("RestaurantId"));
	            o.setTotalAmount(
	                    rs.getDouble("totalAmount"));
	            o.setStatus(
	                    rs.getString("status"));
	            o.setPaymentMethod(
	                    rs.getString("paymentMethod"));

	            list.add(o);
	        }

	    }
	    catch(Exception e) {

	        e.printStackTrace();
	    }

	    return list;
	}
}
