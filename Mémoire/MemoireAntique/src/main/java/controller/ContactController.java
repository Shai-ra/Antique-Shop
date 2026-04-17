package controller;

import dao.ContactDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ContactMessage;
import util.RequestUtil;
import util.ValidationUtil;

@WebServlet("/contact")
public class ContactController extends HttpServlet {
    private final ContactDAO contactDAO = new ContactDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/public/contact.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            if (!ValidationUtil.isValidName(request.getParameter("name"))
                    || !ValidationUtil.isValidEmail(request.getParameter("email"))
                    || !ValidationUtil.isNotEmpty(request.getParameter("message"))) {
                throw new Exception("Name, email and message are required.");
            }
            ContactMessage message = new ContactMessage();
            message.setName(request.getParameter("name").trim());
            message.setEmail(request.getParameter("email").trim());
            message.setSubject(request.getParameter("subject"));
            message.setMessage(request.getParameter("message").trim());
            contactDAO.insertMessage(message);
            RequestUtil.flash(request, "success", "Your message has been sent to the MÃ©moire Antique team.");
            response.sendRedirect(request.getContextPath() + "/contact");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/public/contact.jsp").forward(request, response);
        }
    }
}

