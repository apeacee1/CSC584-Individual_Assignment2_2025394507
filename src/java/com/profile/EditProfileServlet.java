package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/editProfile")
public class EditProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        if (studentID == null || studentID.trim().isEmpty()) {
            response.sendRedirect("viewProfiles");
            return;
        }

        try {
            ProfileDAO dao = new ProfileDAO();

            ProfileBean profile =
                    dao.getProfileByStudentID(studentID);

            if (profile != null) {

                request.setAttribute("profile", profile);

            } else {

                request.setAttribute("error",
                        "Profile not found.");
            }

        } catch (SQLException e) {

            log("Error retrieving profile for editing", e);

            request.setAttribute("error",
                    "Unable to retrieve profile.");
        }

        request.getRequestDispatcher("editProfile.jsp")
                .forward(request, response);
    }
}