package fonik.app.persistence;

import fonik.app.entity.User;

import org.hibernate.Session;


/**
 * The type User dao.
 */
public class UserDao extends GenericDao<User> {
    /**
     * Instantiates a new User dao.
     */
    public UserDao() {
        super(User.class);
    }

    /**
     * Add user int.
     *
     * @param user the user
     * @return the int
     */
    public int addUser(User user) {
        return insert(user);
    }

    /**
     * Gets by email.
     *
     * @param email the email
     * @return the by email
     */
    public User getByEmail(String email) {

        try (Session session = sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM User WHERE email = :email", User.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }
}

