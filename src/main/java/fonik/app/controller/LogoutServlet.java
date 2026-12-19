package fonik.app.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * The type Logout servlet.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private String logoutURL;
    private String logoutRedirectURL;
    private String clientId;

    /**
     *
     * @throws ServletException
     */

    @Override
    public void init() throws ServletException {
        Properties properties = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("cognito.properties")) {

            if (input == null) {
                throw new ServletException("cognito.properties not found");
            }

            properties.load(input);

            logoutURL = properties.getProperty("logoutURL");
            logoutRedirectURL = properties.getProperty("logoutRedirectURL");
            clientId = properties.getProperty("client.id");

            if (logoutURL == null || logoutRedirectURL == null || clientId == null) {
                throw new ServletException("Missing Cognito logout configuration");
            }

        } catch (IOException e) {
            throw new ServletException("Could not load Cognito properties", e);
        }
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
     * @throws IOException
     */

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws IOException {

        // End the user's local application session.
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        // Build the Cognito logout URL.
        String redirect = logoutURL
                + "?client_id=" + URLEncoder.encode(clientId, StandardCharsets.UTF_8.name())
                + "&logout_uri=" + URLEncoder.encode(logoutRedirectURL, StandardCharsets.UTF_8.name());

        // Redirect the browser to Cognito.
        response.sendRedirect(redirect);
    }
}
