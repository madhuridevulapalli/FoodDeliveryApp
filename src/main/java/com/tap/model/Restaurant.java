package com.tap.model;

public class Restaurant {
	int RestaurantId;
    String Name;
    String CuisineType;
    int DeliveryTime;
    String Address;
    int AdminUserID;
    float Rating;
    boolean IsActive;
    
	public Restaurant() {
		
	}
	
	
	public Restaurant(int restaurantId, String name, String cuisineType, int deliveryTime, String address,
			int adminUserID, float rating, boolean isActive) {
		super();
		RestaurantId = restaurantId;
		Name = name;
		CuisineType = cuisineType;
		DeliveryTime = deliveryTime;
		Address = address;
		AdminUserID = adminUserID;
		Rating = rating;
		IsActive = isActive;
	}


	public Restaurant(String name, String cuisineType, int deliveryTime, String address, int adminUserID, float rating,
			boolean isActive) {
		super();
		Name = name;
		CuisineType = cuisineType;
		DeliveryTime = deliveryTime;
		Address = address;
		AdminUserID = adminUserID;
		Rating = rating;
		IsActive = isActive;
	}
	public int getRestaurantId() {
		return RestaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		RestaurantId = restaurantId;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public String getCuisineType() {
		return CuisineType;
	}


	public void setCuisineType(String cuisineType) {
		CuisineType = cuisineType;
	}


	public int getDeliveryTime() {
		return DeliveryTime;
	}


	public void setDeliveryTime(int deliveryTime) {
		DeliveryTime = deliveryTime;
	}


	public String getAddress() {
		return Address;
	}


	public void setAddress(String address) {
		Address = address;
	}


	public int getAdminUserID() {
		return AdminUserID;
	}


	public void setAdminUserID(int adminUserID) {
		AdminUserID = adminUserID;
	}


	public float getRating() {
		return Rating;
	}


	public void setRating(float rating) {
		Rating = rating;
	}


	public boolean isIsActive() {
		return IsActive;
	}


	public void setIsActive(boolean isActive) {
		IsActive = isActive;
	}
	

	@Override
	public String toString() {
		return "Restaurant [RestaurantId=" + RestaurantId + ", Name=" + Name + ", CuisineType=" + CuisineType
				+ ", DeliveryTime=" + DeliveryTime + ", Address=" + Address + ", AdminUserID=" + AdminUserID
				+ ", Rating=" + Rating + ", IsActive=" + IsActive + "]";
	}

}
