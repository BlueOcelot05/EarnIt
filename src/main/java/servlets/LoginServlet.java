package servlets;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate user credentials using UserDao
        boolean isAuthenticated = UserDao.INSTANCE.authenticateUser(email, password);

        if (isAuthenticated) {
            // Retrieve user ID from UserDao
            int userId = UserDao.INSTANCE.getUserIdByEmail(email);

            // Start a session (create a new session if one doesn't exist)
            HttpSession session = request.getSession(true);

            // Set session attributes
            session.setAttribute("userId", userId);

            // Redirect or send response indicating successful login
            response.sendRedirect("/dashboard");
        } else {
            // Handle authentication failure (e.g., redirect to login page with error message)
            response.sendRedirect("/login?error=authentication_failed");
        }
    }
}
