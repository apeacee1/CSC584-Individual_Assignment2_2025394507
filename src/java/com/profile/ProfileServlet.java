package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Get form parameters
        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction =
                request.getParameter("introduction");

        // Create ProfileBean object
        ProfileBean profile = new ProfileBean();

        profile.setName(name);
        profile.setStudentID(studentId);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);

        // Save profile into database
        try {
            ProfileDAO dao = new ProfileDAO();

            boolean saved = dao.insertProfile(profile);

            if (saved) {
                request.setAttribute("message",
                        "Profile saved successfully!");
            } else {
                request.setAttribute("message",
                        "Profile could not be saved.");
            }

        } catch (SQLException e) {

            log("Error saving profile", e);

            request.setAttribute("message",
                    "Unable to save profile. Please check your information.");
        }

        // Pass profile information to JSP
        request.setAttribute("name", name);
        request.setAttribute("studentId", studentId);
        request.setAttribute("programme", programme);
        request.setAttribute("email", email);
        request.setAttribute("hobbies", hobbies);
        request.setAttribute("introduction", introduction);

        request.getRequestDispatcher("Profile.jsp")
                .forward(request, response);
    }
}