package fonik.app.entity;

import javax.persistence.*;

/**
 * A class to represent a German vocabulary entry.
 */
@Entity
@Table(name = "vocabulary")
public class Vocabulary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "german_word", nullable = false)
    private String germanWord;

    @Column(name = "english_meaning", nullable = false)
    private String englishMeaning;

    @Column(name = "article")
    private String article;

    @Column(name = "plural")
    private String plural;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * Instantiates a new Vocabulary.
     */
    public Vocabulary() {
    }

    /**
     * Instantiates a new Vocabulary.
     *
     * @param germanWord     German word
     * @param englishMeaning English meaning
     * @param article        German article
     * @param plural         plural form
     * @param user           owner of vocabulary entry
     */
    public Vocabulary(String germanWord,
                      String englishMeaning,
                      String article,
                      String plural,
                      User user) {

        this.germanWord = germanWord;
        this.englishMeaning = englishMeaning;
        this.article = article;
        this.plural = plural;
        this.user = user;
    }


    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets id.
     *
     * @param id the id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets german word.
     *
     * @return the german word
     */
    public String getGermanWord() {
        return germanWord;
    }

    /**
     * Sets german word.
     *
     * @param germanWord the german word
     */
    public void setGermanWord(String germanWord) {
        this.germanWord = germanWord;
    }

    /**
     * Gets english meaning.
     *
     * @return the english meaning
     */
    public String getEnglishMeaning() {
        return englishMeaning;
    }

    /**
     * Sets english meaning.
     *
     * @param englishMeaning the english meaning
     */
    public void setEnglishMeaning(String englishMeaning) {
        this.englishMeaning = englishMeaning;
    }

    /**
     * Gets article.
     *
     * @return the article
     */
    public String getArticle() {
        return article;
    }

    /**
     * Sets article.
     *
     * @param article the article
     */
    public void setArticle(String article) {
        this.article = article;
    }

    /**
     * Gets plural.
     *
     * @return the plural
     */
    public String getPlural() {
        return plural;
    }

    /**
     * Sets plural.
     *
     * @param plural the plural
     */
    public void setPlural(String plural) {
        this.plural = plural;
    }

    /**
     * Gets user.
     *
     * @return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets user.
     *
     * @param user the user
     */
    public void setUser(User user) {
        this.user = user;
    }

}