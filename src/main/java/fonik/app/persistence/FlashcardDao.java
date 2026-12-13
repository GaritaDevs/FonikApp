
package fonik.app.persistence;

import fonik.app.entity.Flashcard;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

/**
 * The type Flashcard dao.
 */
public class FlashcardDao extends GenericDao<Flashcard> {

    /**
     * Instantiates a new Flashcard dao.
     */
    public FlashcardDao() {
        super(Flashcard.class);
    }

    /**
     * Gets by user id.
     *
     * @param userId the user id
     * @return the by user id
     */
    public List<Flashcard> getByUserId(int userId) {

        try (Session session = sessionFactory.openSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();

            CriteriaQuery<Flashcard> query =
                    builder.createQuery(Flashcard.class);

            Root<Flashcard> root = query.from(Flashcard.class);

            query.select(root)
                    .where(builder.equal(
                            root.get("user").get("id"), userId
                    ));

            return session.createQuery(query).getResultList();
        }
    }

    /**
     * Delete by id and user id.
     *
     * @param flashcardId the flashcard id
     * @param userId      the user id
     */
    public void deleteByIdAndUserId(int flashcardId, int userId) {
        try (Session session = sessionFactory.openSession()) {
            org.hibernate.Transaction transaction = session.beginTransaction();

            try {
                session.createQuery(
                                "DELETE FROM Flashcard f " +
                                        "WHERE f.id = :flashcardId " +
                                        "AND f.user.id = :userId"
                        )
                        .setParameter("flashcardId", flashcardId)
                        .setParameter("userId", userId)
                        .executeUpdate();

                transaction.commit();

            } catch (RuntimeException e) {
                transaction.rollback();
                throw e;
            }
        }
    }
}
