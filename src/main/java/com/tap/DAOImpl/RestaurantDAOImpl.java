package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBconnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_Query =
            "INSERT INTO Restaurant(Name,CuisineType,DeliveryTime,Address,AdminUserID,Rating,IsActive) VALUES(?,?,?,?,?,?,?)";

    private static final String SELECT_Query =
            "SELECT * FROM Restaurant where RestaurantId=?";

    private static final String UPDATE_Query =
            "UPDATE Restaurant SET Name=?, CuisineType=?, DeliveryTime=?, Address=?, AdminUserID=?, Rating=?, IsActive=? where RestaurantId=?";

    private static final String DELETE_Query =
            "DELETE FROM Restaurant where RestaurantId=?";

    private static final String SELECT_All_Query =
            "SELECT * FROM Restaurant";



    @Override
    public void addRestaurant(Restaurant Restaurant) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(INSERT_Query);

            stmt.setString(1, Restaurant.getName());
            stmt.setString(2, Restaurant.getCuisineType());
            stmt.setInt(3, Restaurant.getDeliveryTime());
            stmt.setString(4, Restaurant.getAddress());
            stmt.setInt(5, Restaurant.getAdminUserID());
            stmt.setFloat(6, Restaurant.getRating());
            stmt.setBoolean(7, Restaurant.isIsActive());

            stmt.executeUpdate();

            System.out.println("Restaurant Added");

        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }



    @Override
    public Restaurant getRestaurant(int RestaurantId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(SELECT_Query);

            stmt.setInt(1, RestaurantId);

            ResultSet res = stmt.executeQuery();

            while(res.next()) {

                int id = res.getInt("RestaurantId");
                String name = res.getString("Name");
                String cuisineType = res.getString("CuisineType");
                int deliveryTime = res.getInt("DeliveryTime");
                String address = res.getString("Address");
                int adminUserID = res.getInt("AdminUserID");
                float rating = res.getFloat("Rating");
                boolean isActive = res.getBoolean("IsActive");

                Restaurant r = new Restaurant(
                        id,
                        name,
                        cuisineType,
                        deliveryTime,
                        address,
                        adminUserID,
                        rating,
                        isActive);

                return r;
            }

        }
        catch(SQLException e) {
            e.printStackTrace();
        }

        return null;
    }



    @Override
    public void updateRestaurant(Restaurant Restaurant) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(UPDATE_Query);

            stmt.setString(1, Restaurant.getName());
            stmt.setString(2, Restaurant.getCuisineType());
            stmt.setInt(3, Restaurant.getDeliveryTime());
            stmt.setString(4, Restaurant.getAddress());
            stmt.setInt(5, Restaurant.getAdminUserID());
            stmt.setFloat(6, Restaurant.getRating());
            stmt.setBoolean(7, Restaurant.isIsActive());

            stmt.setInt(8, Restaurant.getRestaurantId());

            stmt.executeUpdate();

            System.out.println("Restaurant Updated");

        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }



    @Override
    public void deleteRestaurant(int RestaurantId) {

        Connection con = DBconnection.getConnection();

        try {

            PreparedStatement stmt =
                    con.prepareStatement(DELETE_Query);

            stmt.setInt(1, RestaurantId);

            stmt.executeUpdate();

            System.out.println("Restaurant Deleted");

        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }



    @Override
    public List<Restaurant> getAllRestaurant() {

        ArrayList<Restaurant> list =
                new ArrayList<>();

        Connection con = DBconnection.getConnection();

        try {

            Statement stmt = con.createStatement();

            ResultSet res =
                    stmt.executeQuery(SELECT_All_Query);

            while(res.next()) {

                int id = res.getInt("RestaurantId");
                String name = res.getString("Name");
                String cuisineType = res.getString("CuisineType");
                int deliveryTime = res.getInt("DeliveryTime");
                String address = res.getString("Address");
                int adminUserID = res.getInt("AdminUserID");
                float rating = res.getFloat("Rating");
                boolean isActive = res.getBoolean("IsActive");

                Restaurant r = new Restaurant(
                        id,
                        name,
                        cuisineType,
                        deliveryTime,
                        address,
                        adminUserID,
                        rating,
                        isActive);

                list.add(r);
            }

        }
        catch(SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<Restaurant> searchRestaurant(
            String keyword) {

        List<Restaurant> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBconnection.getConnection();

            String sql =
                    "SELECT * FROM restaurant WHERE Name LIKE ?";

            PreparedStatement pstmt =
                    con.prepareStatement(sql);

            pstmt.setString(1,
                    "%" + keyword + "%");

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                Restaurant r =
                        new Restaurant();

                r.setRestaurantId(
                        rs.getInt("RestaurantId"));

                r.setName(
                        rs.getString("Name"));

                r.setCuisineType(
                        rs.getString("CuisineType"));

                list.add(r);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}