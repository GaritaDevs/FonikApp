package fonik.app.persistence;

import fonik.app.entity.Vocabulary;
import org.hibernate.Session;

import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

/**
 * The type Vocabulary dao.
 */
public class VocabularyDao extends GenericDao<Vocabulary> {

    /**
     * Instantiates a new Vocabulary dao.
     */
    public VocabularyDao() {
        super(Vocabulary.class);
    }

    /**
     * Gets by user id.
     *
     * @param userId the user id
     * @return the by user id
     */
    public List<Vocabulary> getByUserId(int userId) {

        try (Session session = sessionFactory.openSession()) {

            CriteriaQuery<Vocabulary> query =
                    session.getCriteriaBuilder()
                            .createQuery(Vocabulary.class);

            Root<Vocabulary> root = query.from(Vocabulary.class);

            query.select(root)
                    .where(session.getCriteriaBuilder()
                            .equal(root.get("user").get("id"), userId));

            return session.createQuery(query).getResultList();
        }
    }
}