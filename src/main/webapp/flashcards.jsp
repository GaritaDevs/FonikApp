
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Flashcards - Fonik App</title>
    <link rel="stylesheet" href="css/index.css">
    <link rel="stylesheet" href="css/flashcards.css">
</head>
<body>

<jsp:include page="/includes/navbar.jsp" />


<main class="container">

    <div class="page-header">
        <div>
            <h1>My Flashcards</h1>
            <p>Practice your German vocabulary one card at a time.</p>
        </div>

        <a href="addFlashcard" class="add-button">+ Create Flashcard</a>
    </div>

    <div class="flashcard-grid">

        <c:forEach var="card" items="${flashcards}">
            <div class="flashcard-wrapper">

                <label class="flashcard">
                    <input type="checkbox" class="flip-checkbox">

                    <div class="flashcard-inner">

                        <div class="flashcard-front">
                            <h2>${card.front}</h2>
                            <span>German</span>
                            <p>Click to reveal translation</p>
                        </div>

                        <div class="flashcard-back">
                            <h2>${card.back}</h2>
                            <span>English</span>
                            <p>Click to return</p>
                        </div>

                    </div>
                </label>

                <form action="addFlashcard" method="post"
                      class="delete-form"
                      onsubmit="return confirm('Are you sure you want to delete this flashcard?');">

                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="${card.id}">

                    <button type="submit" class="delete-button">×</button>
                </form>

            </div>
        </c:forEach>

    </div>

</main>

</body>
</html>
