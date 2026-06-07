package com.tap.DAO;

import java.util.List;

import com.tap.model.order;


public interface orderDAO {
	int addorder(order order);
	order getorder(int orderId);
	void updateorder(order order);
	void deleteorder(int orderId);
	List<order> getAllorder();
	
	
}











