
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>Fonik App</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/editVocabulary.css">

</head>

<body>

<nav class="navbar">
    <div class="logo">Fonik App</div>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/login.jsp">Dashboard</a>
        <a href="${pageContext.request.contextPath}/vocabulary">My Vocabulary</a>
        <a href="${pageContext.request.contextPath}/addVocabulary">Add Vocabulary</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>

    <div class="user-profile">
        <span>&#128100;</span>
        <span>${sessionScope.userName}</span>
    </div>
</nav>

<main class="vocabulary-container">

    <section class="vocabulary-header">
        <div>
            <h1>Edit Vocabulary</h1>
            <p>Update the information for your German word.</p>
        </div>
    </section>

    <section class="vocabulary-table-section">

        <form action="${pageContext.request.contextPath}/vocabulary" method="post">

            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="${vocabulary.id}">

            <div class="form-group">
                <label for="germanWord">German Word</label>
                <input type="text" id="germanWord" name="germanWord"
                       value="<c:out value='${vocabulary.germanWord}'/>" required>
            </div>

            <div class="form-group">
                <label for="englishMeaning">English Meaning</label>
                <input type="text" id="englishMeaning" name="englishMeaning"
                       value="<c:out value='${vocabulary.englishMeaning}'/>" required>
            </div>

            <div class="form-group">
                <label for="article">Article</label>
                <select id="article" name="article">
                    <option value="">Select Article</option>
                    <option value="der" ${vocabulary.article == 'der' ? 'selected' : ''}>der</option>
                    <option value="die" ${vocabulary.article == 'die' ? 'selected' : ''}>die</option>
                    <option value="das" ${vocabulary.article == 'das' ? 'selected' : ''}>das</option>
                </select>
            </div>

            <div class="form-group">
                <label for="plural">Plural</label>
                <input type="text" id="plural" name="plural"
                       value="<c:out value='${vocabulary.plural}'/>">
            </div>

            <div class="action-buttons">
                <button type="submit" class="edit-button">Save Changes</button>

                <a href="${pageContext.request.contextPath}/vocabulary"
                   class="delete-button">Cancel</a>
            </div>

        </form>

    </section>

</main>

</body>
</html>
