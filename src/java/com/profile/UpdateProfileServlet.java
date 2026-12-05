package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        ProfileBean profile = new ProfileBean();

        profile.setStudentID(studentID);
        profile.setName(name);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);

        try {

            ProfileDAO dao = new ProfileDAO();

            boolean updated = dao.updateProfile(profile);

            if (updated) {

                request.setAttribute("message",
                        "Profile updated successfully!");

                request.setAttribute("profiles",
                        dao.getAllProfiles());

                request.getRequestDispatcher("viewProfiles.jsp")
                        .forward(request, response);

            } else {

                request.setAttribute("profile",
                        dao.getProfileByStudentID(studentID));

                request.setAttribute("error",
                        "Profile could not be updated.");

                request.getRequestDispatcher("editProfile.jsp")
                        .forward(request, response);
            }

        } catch (SQLException e) {

            log("Error updating profile", e);

            request.setAttribute("profile", profile);

            request.setAttribute("error",
                    "Unable to update profile. Please try again.");

            request.getRequestDispatcher("editProfile.jsp")
                    .forward(request, response);
        }
    }
}