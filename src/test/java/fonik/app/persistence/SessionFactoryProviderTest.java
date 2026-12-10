package fonik.app.persistence;

import org.hibernate.Session;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;


/**
 * The type Session factory provider test.
 */
public class SessionFactoryProviderTest {

    /**
     * Test session factory.
     */
    @Test
    public void testSessionFactory() {

        assertNotNull(SessionFactoryProvider.getSessionFactory());

        Session session = SessionFactoryProvider
                .getSessionFactory()
                .openSession();

        assertNotNull(session);

        session.close();
    }
}