
package fonik.app.controller;

import fonik.app.entity.Flashcard;
import fonik.app.entity.User;
import fonik.app.persistence.FlashcardDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import fonik.app.persistence.GenericDao;

@WebServlet("/addFlashcard")
public class AddFlashcardServlet extends HttpServlet {

    private final FlashcardDao flashcardDao = new FlashcardDao();
    private final GenericDao<User> userDao = new GenericDao<>(User.class);

    /**
     *
     * @param request   an {@link HttpServletRequest} object that
     *                  contains the request the client has made
     *                  of the servlet
     *
     * @param response  an {@link HttpServletResponse} object that
     *                  contains the response the servlet sends
     *                  to the client
     *
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        request.getRequestDispatcher("/addFlashcard.jsp")
                .forward(request, response);
    }

    /**
     *
     * @param request   an {@link HttpServletRequest} object that
     *                  contains the request the client has made
     *                  of the servlet
     *
     * @param response  an {@link HttpServletResponse} object that
     *                  contains the response the servlet sends
     *                  to the client
     *
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userName") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String email = (String) session.getAttribute("userName");
        User user = userDao.getByEmail(email);

        if (user == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("delete".equals(action)) {

            try {
                int flashcardId = Integer.parseInt(
                        request.getParameter("id"));

                flashcardDao.deleteByIdAndUserId(
                        flashcardId, user.getId());

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid flashcard ID.");
                return;
            }

            response.sendRedirect(
                    request.getContextPath() + "/flashcards");
            return;
        }

        if ("add".equals(action)) {

            String front = request.getParameter("front");
            String back = request.getParameter("back");

            if (front == null || front.trim().isEmpty()
                    || back == null || back.trim().isEmpty()) {

                request.setAttribute("errorMessage",
                        "Both fields are required.");

                request.getRequestDispatcher("/addFlashcard.jsp")
                        .forward(request, response);
                return;
            }

            Flashcard flashcard = new Flashcard();
            flashcard.setFront(front.trim());
            flashcard.setBack(back.trim());
            flashcard.setUser(user);

            flashcardDao.insert(flashcard);

            response.sendRedirect(
                    request.getContextPath() + "/flashcards");
            return;
        }

        response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                "Invalid action.");
    }
}