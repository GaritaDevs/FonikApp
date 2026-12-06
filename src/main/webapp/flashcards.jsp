
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Flashcards - Fonik App</title>
    <link rel="stylesheet" href="css/flashcards.css">
</head>
<body>

<nav class="navbar">
    <div class="logo">Fonik App</div>

    <div class="nav-links">
        <a href="login.jsp">Dashboard</a>
        <a href="vocabulary">My Vocabulary</a>
        <a href="addVocabulary">Add Vocabulary</a>
        <a href="flashcards" class="active">Flashcards</a>
        <a href="logout">Logout</a>
    </div>
</nav>

<main class="container">

    <div class="page-header">
        <div>
            <h1>My Flashcards</h1>
            <p>Practice your German vocabulary one card at a time.</p>
        </div>

        <a href="addFlashcard" class="add-button">+ Create Flashcard</a>
    </div>

    <div class="flashcard-grid">

        <c:choose>
            <c:when test="${not empty flashcards}">

                <c:forEach var="card" items="${flashcards}">
                    <div class="flashcard">
                        <div class="flashcard-front">
                            <h2>${card.front}</h2>
                            <span>German</span>
                        </div>

                        <div class="flashcard-back">
                            <h3>${card.back}</h3>
                            <span>English</span>
                        </div>
                    </div>
                </c:forEach>

            </c:when>

            <c:otherwise>
                <div class="empty-state">
                    <h2>No flashcards yet</h2>
                    <p>Create your first flashcard to start practicing.</p>
                </div>
            </c:otherwise>
        </c:choose>

    </div>

</main>

</body>
</html>
