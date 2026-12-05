package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteProfile")
public class DeleteProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        if (studentID == null || studentID.trim().isEmpty()) {
            response.sendRedirect("viewProfiles");
            return;
        }

        try {
            ProfileDAO dao = new ProfileDAO();

            boolean deleted = dao.deleteProfile(studentID);

            if (deleted) {
                request.setAttribute("message",
                        "Profile deleted successfully!");
            } else {
                request.setAttribute("error",
                        "Profile could not be deleted.");
            }

            request.setAttribute("profiles", dao.getAllProfiles());

        } catch (SQLException e) {

            log("Error deleting profile", e);

            request.setAttribute("error",
                    "Unable to delete profile.");
        }

        request.getRequestDispatcher("viewProfiles.jsp")
                .forward(request, response);
    }
}
