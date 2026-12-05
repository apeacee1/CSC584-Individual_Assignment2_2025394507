package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/viewProfiles")
public class ViewProfilesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            ProfileDAO dao = new ProfileDAO();

            List<ProfileBean> profiles = dao.getAllProfiles();

            request.setAttribute("profiles", profiles);

        } catch (SQLException e) {
            log("Error retrieving profiles", e);

            request.setAttribute("error",
                    "Unable to retrieve profile records.");
        }

        request.getRequestDispatcher("viewProfiles.jsp")
                .forward(request, response);
    }
}