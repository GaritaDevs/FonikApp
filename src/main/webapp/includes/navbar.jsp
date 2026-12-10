<nav class="navbar">

    <div class="logo">
        Fonik App
    </div>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/login.jsp">Dashboard</a>
        <a href="${pageContext.request.contextPath}/vocabulary">My Vocabulary</a>
        <a href="${pageContext.request.contextPath}/addVocabulary">Add Vocabulary</a>
        <a href="${pageContext.request.contextPath}/flashcards">FlashCards</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>

    <div class="user-profile">
        <span class="user-icon">&#128100;</span>
        <span>${sessionScope.userName}</span>
    </div>

</nav>