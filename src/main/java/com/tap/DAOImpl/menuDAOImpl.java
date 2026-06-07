package com.tap.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.menuDAO;
import com.tap.model.menu;
import com.tap.util.DBconnection;

public class menuDAOImpl implements menuDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO menu (RestaurantId,itemName,description,price,isAvailable,category,createdAt,updatedAt,deletedAt) VALUES (?,?,?,?,?,?,?,?,?)";

    private static final String SELECT_QUERY =
            "SELECT * FROM menu WHERE menuId=?";

    private static final String UPDATE_QUERY =
            "UPDATE menu SET itemName=?, description=?, price=?, isAvailable=?, category=?, updatedAt=? WHERE menuId=?";

    private static final String DELETE_QUERY =
            "DELETE FROM menu WHERE menuId=?";

    private static final String SELECT_ALL_QUERY =
            "SELECT * FROM menu";

    @Override
    public void addMenu(menu menu) {

        Connection con = DBconnection.getConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);

            stmt.setInt(1, menu.getRestaurantId());
            stmt.setString(2, menu.getItemName());
            stmt.setString(3, menu.getDescription());
            stmt.setInt(4, menu.getPrice());
            stmt.setInt(5, menu.getIsAvailable());
            stmt.setString(6, menu.getCategory());

            stmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            stmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
            stmt.setNull(9, Types.TIMESTAMP);

            int rows = stmt.executeUpdate();

            System.out.println(rows + " Menu Added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public menu getMenu(int menuId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
            stmt.setInt(1, menuId);

            ResultSet res = stmt.executeQuery();

            if (res.next()) {

                return new menu(
                        res.getInt("menuId"),
                        res.getInt("RestaurantId"),
                        res.getString("itemName"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getInt("isAvailable"),
                        res.getString("category"),
                        res.getTimestamp("createdAt"),
                        res.getTimestamp("updatedAt"),
                        res.getTimestamp("deletedAt")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void updateMenu(menu menu) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);

            stmt.setString(1, menu.getItemName());
            stmt.setString(2, menu.getDescription());
            stmt.setInt(3, menu.getPrice());
            stmt.setInt(4, menu.getIsAvailable());
            stmt.setString(5, menu.getCategory());
            stmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(7, menu.getMenuId());

            int rows = stmt.executeUpdate();

            System.out.println(rows + " Menu Updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMenu(int menuId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
            stmt.setInt(1, menuId);

            int rows = stmt.executeUpdate();

            System.out.println(rows + " Menu Deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<menu> getAllMenu() {

        List<menu> list = new ArrayList<>();

        Connection con = DBconnection.getConnection();

        try {

            Statement stmt = con.createStatement();

            ResultSet res = stmt.executeQuery(SELECT_ALL_QUERY);

            while (res.next()) {

                menu m = new menu(
                        res.getInt("menuId"),
                        res.getInt("RestaurantId"),
                        res.getString("itemName"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getInt("isAvailable"),
                        res.getString("category"),
                        res.getTimestamp("createdAt"),
                        res.getTimestamp("updatedAt"),
                        res.getTimestamp("deletedAt")
                );

                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    @Override
    public List<menu> getMenuByRestaurantId(int restaurantId) {

        List<menu> list = new ArrayList<>();

        String query = "SELECT * FROM menu WHERE RestaurantId=?";

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt = con.prepareStatement(query);

            stmt.setInt(1, restaurantId);

            ResultSet res = stmt.executeQuery();

            while(res.next()) {

                menu m = new menu(
                        res.getInt("menuId"),
                        res.getInt("RestaurantId"),
                        res.getString("itemName"),
                        res.getString("description"),
                        res.getInt("price"),
                        res.getInt("isAvailable"),
                        res.getString("category"),
                        res.getTimestamp("createdAt"),
                        res.getTimestamp("updatedAt"),
                        res.getTimestamp("deletedAt")
                );

                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}