package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.orderitemDAO;
import com.tap.model.orderitem;
import com.tap.util.DBconnection;

public class orderitemDAOImpl implements orderitemDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO orderitem(orderId,menuId,quantity,itemTotal) VALUES(?,?,?,?)";

    private static final String SELECT_QUERY =
            "SELECT * FROM orderitem WHERE orderitemId=?";

    private static final String UPDATE_QUERY =
            "UPDATE orderitem SET orderId=?, menuId=?, quantity=?, itemTotal=? WHERE orderitemId=?";

    private static final String DELETE_QUERY =
            "DELETE FROM orderitem WHERE orderitemId=?";

    private static final String SELECT_ALL_QUERY =
            "SELECT * FROM orderitem";

    @Override
    public void addorderitem(orderitem oi) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(INSERT_QUERY);

            stmt.setInt(1, oi.getOrderId());
            stmt.setInt(2, oi.getMenuId());
            stmt.setInt(3, oi.getQuantity());
            stmt.setDouble(4, oi.getItemTotal());

            stmt.executeUpdate();

        }
        catch(SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public orderitem getorderitem(int orderitemId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(SELECT_QUERY);

            stmt.setInt(1, orderitemId);

            ResultSet res = stmt.executeQuery();

            while(res.next()) {

                int id = res.getInt("orderitemId");
                int orderId = res.getInt("orderId");
                int menuId = res.getInt("menuId");
                int quantity = res.getInt("quantity");
                double itemTotal = res.getDouble("itemTotal");

                orderitem oi = new orderitem(
                        id,
                        orderId,
                        menuId,
                        quantity,
                        itemTotal
                );

                return oi;
            }

        }
        catch(SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void updateorderitem(orderitem oi) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(UPDATE_QUERY);

            stmt.setInt(1, oi.getOrderId());
            stmt.setInt(2, oi.getMenuId());
            stmt.setInt(3, oi.getQuantity());
            stmt.setDouble(4, oi.getItemTotal());
            stmt.setInt(5, oi.getOrderitemId());

            stmt.executeUpdate();

        }
        catch(SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void deleteorderitem(int orderitemId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(DELETE_QUERY);

            stmt.setInt(1, orderitemId);

            stmt.executeUpdate();

        }
        catch(SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<orderitem> getAllorderitem() {

        ArrayList<orderitem> list =
                new ArrayList<orderitem>();

        Connection con = DBconnection.getConnection();

        try {

            Statement stmt = con.createStatement();

            ResultSet res =
                    stmt.executeQuery(SELECT_ALL_QUERY);

            while(res.next()) {

                int id = res.getInt("orderitemId");
                int orderId = res.getInt("orderId");
                int menuId = res.getInt("menuId");
                int quantity = res.getInt("quantity");
                double itemTotal = res.getDouble("itemTotal");

                orderitem oi = new orderitem(
                        id,
                        orderId,
                        menuId,
                        quantity,
                        itemTotal
                );

                list.add(oi);
            }

        }
        catch(SQLException e) {

            e.printStackTrace();
        }

        return list;
    }
    public List<orderitem> getOrderItemsByOrderId(int orderId) {

        List<orderitem> list = new ArrayList<>();

        try {

            Connection con = DBconnection.getConnection();

            String sql =
                    "SELECT * FROM orderitem WHERE orderId=?";

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {

                orderitem oi = new orderitem();

                oi.setOrderitemId(
                        rs.getInt("orderitemId"));

                oi.setOrderId(
                        rs.getInt("orderId"));

                oi.setMenuId(
                        rs.getInt("menuId"));

                oi.setQuantity(
                        rs.getInt("quantity"));

                oi.setItemTotal(
                        rs.getDouble("itemTotal"));

                list.add(oi);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}