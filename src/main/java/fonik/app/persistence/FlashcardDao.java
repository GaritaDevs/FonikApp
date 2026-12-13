
package fonik.app.persistence;

import fonik.app.entity.Flashcard;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public class FlashcardDao extends GenericDao<Flashcard> {

    public FlashcardDao() {
        super(Flashcard.class);
    }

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
