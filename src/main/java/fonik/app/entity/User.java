
package fonik.app.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * A class to represent a user.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )

    private List<Vocabulary> vocabulary = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Flashcard> flashcards = new ArrayList<>();

    /**
     * Instantiates a new User.
     */
    public User() {
    }

    /**
     * Instantiates a new User.
     *
     * @param email the email
     */
    public User(String email) {
        this.email = email;
    }

    /**
     * Adds a vocabulary entry to this user.
     *
     * @param vocabularyEntry vocabulary entry to add
     */
    public void addVocabulary(Vocabulary vocabularyEntry) {
        vocabulary.add(vocabularyEntry);
        vocabularyEntry.setUser(this);
    }

    /**
     * Removes a vocabulary entry from this user.
     *
     * @param vocabularyEntry vocabulary entry to remove
     */
    public void removeVocabulary(Vocabulary vocabularyEntry) {
        vocabulary.remove(vocabularyEntry);
        vocabularyEntry.setUser(null);
    }

    /**
     * Gets vocabulary.
     *
     * @return the vocabulary
     */
    public List<Vocabulary> getVocabulary() {
        return vocabulary;
    }

    /**
     * Sets vocabulary.
     *
     * @param vocabulary the vocabulary
     */
    public void setVocabulary(List<Vocabulary> vocabulary) {
        this.vocabulary = vocabulary;
    }

    /**
     * Gets email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets email.
     *
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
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
     * Gets flashcards.
     *
     * @return the flashcards
     */
    public List<Flashcard> getFlashcards() {
        return flashcards;
    }
}