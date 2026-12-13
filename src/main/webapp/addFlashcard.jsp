
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Flashcard - Fonik App</title>

    <link rel="stylesheet" href="css/index.css">
    <link rel="stylesheet" href="css/addFlashcard.css">
</head>
<body>

<jsp:include page="/includes/navbar.jsp" />

<main class="container">

    <div class="form-container">
        <h1>Create Flashcard</h1>
        <p>Add a German word and its English translation.</p>

        <form action="addFlashcard" method="post">
        <input type="hidden" name="action" value="add">

            <div class="form-group">
                <label for="front">German Word</label>
                <input type="text"
                       id="front"
                       name="front"
                       placeholder="Example: Hund"
                       maxlength="255"
                       pattern="[A-Za-zÄÖÜäöüß]+"
                       required>
            </div>

            <div class="form-group">
                <label for="back">English Translation</label>
                <input type="text"
                       id="back"
                       name="back"
                       placeholder="Example: Dog"
                       maxlength="255"
                       pattern="[A-Za-zÄÖÜäöüß]+"
                       required>
            </div>

            <button type="submit" class="save-button">
                Save Flashcard
            </button>

            <a href="flashcards" class="cancel-button">Cancel</a>

        </form>
    </div>

</main>

</body>
</html>
