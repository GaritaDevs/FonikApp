
package fonik.app.persistence;

import fonik.app.entity.Flashcard;
import fonik.app.entity.User;
import fonik.app.util.Database;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fonik.app.persistence.GenericDao;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Flashcard dao test.
 */
class FlashcardDaoTest {

    private FlashcardDao flashcardDao;
    private GenericDao<User> userDao;

    /**
     * Sets up.
     */


    @BeforeEach
    void setUp() {
        Database.getInstance().runSQL("cleanDB.sql");

        flashcardDao = new FlashcardDao();
        userDao = new GenericDao<>(User.class);
    }

    /**
     * Gets by user id returns flashcards for correct user.
     */
    @Test
    void getByUserIdReturnsFlashcardsForCorrectUser() {

        // Get the existing test user.
        User user = userDao.getById(1);

        // Create the first flashcard.
        Flashcard flashcard1 = new Flashcard();
        flashcard1.setFront("Hund");
        flashcard1.setBack("Dog");
        flashcard1.setUser(user);

        flashcardDao.insert(flashcard1);

        // Create the second flashcard.
        Flashcard flashcard2 = new Flashcard();
        flashcard2.setFront("Katze");
        flashcard2.setBack("Cat");
        flashcard2.setUser(user);

        flashcardDao.insert(flashcard2);

        // Retrieve the user's flashcards.
        List<Flashcard> flashcards =
                flashcardDao.getByUserId(user.getId());

        // Verify the results.
        assertEquals(7, flashcards.size());
        assertTrue(flashcards.stream()
                .anyMatch(card -> card.getFront().equals("Hund")));

        assertTrue(flashcards.stream()
                .anyMatch(card -> card.getFront().equals("Katze")));
    }

    /**
     * Gets by user id returns empty list when user has no flashcards.
     */
    @Test
    void getByUserIdReturnsEmptyListWhenUserHasNoFlashcards() {

        List<Flashcard> flashcards =
                flashcardDao.getByUserId(9999);

        assertNotNull(flashcards);
        assertTrue(flashcards.isEmpty());
    }
}