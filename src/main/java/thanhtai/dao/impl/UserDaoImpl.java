package thanhtai.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import thanhtai.configs.JPAConfig;
import thanhtai.dao.UserDao;
import thanhtai.entity.User;

public class UserDaoImpl implements UserDao {
	@Override
	public User login(String username, String password) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<User> q = em.createQuery("SELECT u FROM User u WHERE u.username=:u AND u.password=:p",
					User.class);
			q.setParameter("u", username.trim());
			q.setParameter("p", password.trim());
			return q.getSingleResult();
		} catch (NoResultException ex) {
			return null;
		} finally {
			em.close();
		}
	}

	@Override
	public void update(User u) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(u);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	@Override
	public User findById(int id) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			return em.find(User.class, id);
		} finally {
			em.close();
		}
	}
}
