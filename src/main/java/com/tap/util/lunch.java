package com.tap.util;

import com.tap.DAOImpl.menuDAOImpl;
import com.tap.model.menu;

public class lunch {

    public static void main(String[] args) {

        menuDAOImpl dao = new menuDAOImpl();

        menu menu = new menu();

        menu.setRestaurantId(1);
        menu.setItemName("Pizza");
        menu.setDescription("Veg Pizza");
        menu.setPrice(250);
        menu.setIsAvailable(1);
        menu.setCategory("Fast Food");

        dao.addMenu(menu);

        System.out.println("Menu inserted successfully");
    }
}