package fonik.app.persistence;

import fonik.app.entity.User;

import org.hibernate.Session;


public class UserDao extends GenericDao<User> {
    public UserDao() {
        super(User.class);
    }

    public int addUser(User user) {
        return insert(user);
    }

    public User getByEmail(String email) {

        try (Session session = sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM User WHERE email = :email", User.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }
}

