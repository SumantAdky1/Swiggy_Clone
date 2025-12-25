package servlets;

import java.io.IOException;

import connection.DBConnection;
import dao.UserDAO;
import daoImpl.UserDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

public class AddUser extends HttpServlet {

//    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1️⃣ Read form data
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email    = req.getParameter("email");
        String phone    = req.getParameter("phone");
        String address  = req.getParameter("address");
        String role     = req.getParameter("role");

        // 2️⃣ Create User object
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        user.setRole("user");


        // 3️⃣ Call DAO
        UserDAO userDAO = new UserDAOImpl();
        boolean isInserted = userDAO.addUser(user);

        
    }
}

