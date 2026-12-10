package fonik.app.service;

import org.junit.jupiter.api.Test;
import fonik.app.entity.Vocabulary;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The type Wiktapi service test.
 */
public class WiktapiServiceTest {

    /**
     * The Service.
     */
    WiktapiService service = new WiktapiService();

    /**
     * Test get word.
     *
     * @throws Exception the exception
     */
    @Test
    public void testGetWord() throws Exception {



        Words words = service.getWord("Hund");

        assertNotNull(words);
        assertEquals("Hund", words.getWord());
        assertNotNull(words.getEntries());
        assertFalse(words.getEntries().isEmpty());
    }

    /**
     * Test get vocabulary.
     *
     * @throws Exception the exception
     */
    @Test
    public void testGetVocabulary() throws Exception {

        Vocabulary vocabulary = service.getVocabulary("Hund");

        assertNotNull(vocabulary);
        assertEquals("Hund", vocabulary.getGermanWord());
        assertEquals("dog, hound", vocabulary.getEnglishMeaning());
        assertEquals("der", vocabulary.getArticle());
        assertEquals("Hunde", vocabulary.getPlural());
    }
}