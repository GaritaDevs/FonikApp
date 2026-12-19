
-- Reset tables
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS flashcards;
DROP TABLE IF EXISTS vocabulary;
DROP TABLE IF EXISTS users;

SET FOREIGN_KEY_CHECKS = 1;


-- USERS TABLE
CREATE TABLE users (
                       id INT NOT NULL AUTO_INCREMENT,
                       email VARCHAR(100) NOT NULL,
                       PRIMARY KEY (id),
                       UNIQUE KEY email (email)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;


-- VOCABULARY TABLE
CREATE TABLE vocabulary (
                            id INT NOT NULL AUTO_INCREMENT,
                            german_word VARCHAR(100) NOT NULL,
                            english_meaning VARCHAR(255) NOT NULL,
                            article VARCHAR(10) DEFAULT NULL,
                            plural VARCHAR(100) DEFAULT NULL,
                            user_id INT NOT NULL,
                            PRIMARY KEY (id),
                            KEY fk_vocabulary_user (user_id),
                            CONSTRAINT fk_vocabulary_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;


-- FLASHCARDS TABLE
CREATE TABLE flashcards (
                            id INT NOT NULL AUTO_INCREMENT,
                            user_id INT NOT NULL,
                            front VARCHAR(255) NOT NULL,
                            back VARCHAR(255) NOT NULL,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            PRIMARY KEY (id),
                            KEY fk_flashcard_user (user_id),
                            CONSTRAINT fk_flashcard_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;


-- TEST USER
INSERT INTO users (id, email)
VALUES (1, 'test@example.com');


-- TEST VOCABULARY
INSERT INTO vocabulary
(id, german_word, english_meaning, article, plural, user_id)
VALUES
    (4, 'Haus', 'house', 'das', 'Häuser', 1),
    (5, 'Hund', 'dog', 'der', 'Hunde', 1),
    (6, 'Katze', 'cat', 'die', 'Katzen', 1);


-- TEST FLASHCARDS
INSERT INTO flashcards (user_id, front, back)
VALUES
    (1, 'Hund', 'Dog'),
    (1, 'Katze', 'Cat'),
    (1, 'Haus', 'House'),
    (1, 'Apfel', 'Apple'),
    (1, 'Wasser', 'Water');
