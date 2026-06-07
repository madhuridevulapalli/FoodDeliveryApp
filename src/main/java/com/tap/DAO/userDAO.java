package com.tap.DAO;
import java.util.List;

import com.tap.model.user;

public interface userDAO {
	void adduser(user user);
	user getuser(int userId);
	void updateuser(user user);
	void deleteuser(int userId);
	int insert(user user);
	user login(String email, String password);
	List<user> getAllusers();
}
