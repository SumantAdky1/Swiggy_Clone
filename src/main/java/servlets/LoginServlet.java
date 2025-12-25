package servlets;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import model.User;
import dao.UserDAO;
import daoImpl.UserDAOImpl;

public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userDAO.login(username, password);

        if (user != null) {
            HttpSession session = request.getSession(true); // IMPORTANT
            session.setAttribute("user", user);
            session.setAttribute("role", user.getRole());

            if ("admin".equals(user.getRole())) {
                response.sendRedirect("admin/adminHome.html");
            } else {
                response.sendRedirect("user/userHome.html");
            }
        } else {
            response.sendRedirect("login.html?error=true");
        }
    }
}
