package com.tap.DAO;

import java.util.List;
import com.tap.model.Restaurant;

public interface RestaurantDAO {
	void addRestaurant(Restaurant Restaurant);
	Restaurant getRestaurant(int RestaurantId);
	void updateRestaurant(Restaurant Restaurant);
	void deleteRestaurant(int RestaurantId);
	List<Restaurant> getAllRestaurant();

}




