package thanhtai.dao;

import thanhtai.entity.User;

public interface UserDao {
	User login(String username, String password);

	void update(User u);

	User findById(int id);
}
