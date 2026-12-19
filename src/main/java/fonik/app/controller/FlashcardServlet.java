
package fonik.app.controller;

import fonik.app.entity.User;
import fonik.app.persistence.FlashcardDao;
import fonik.app.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;


/**
 * The type Flashcard servlet.
 */
@WebServlet("/flashcards")
public class FlashcardServlet extends HttpServlet {

    private final FlashcardDao flashcardDao = new FlashcardDao();
    private GenericDao<User> userDao;

    @Override
    public void init() throws ServletException {
        userDao = new GenericDao<>(User.class);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in
        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Retrieve the logged-in user
        String email = (String) session.getAttribute("userName");
        User user = userDao.getByEmail(email);

        if (user == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Retrieve only this user's flashcards
        request.setAttribute("flashcards", user.getFlashcards());

        request.getRequestDispatcher("/flashcards.jsp")
                .forward(request, response);
    }
}