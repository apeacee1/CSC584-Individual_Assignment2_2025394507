package com.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/searchProfile")
public class SearchProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        try {
            if (keyword == null || keyword.trim().isEmpty()) {

                request.setAttribute("profiles",
                        new ArrayList<>());

                request.setAttribute("error",
                        "Please enter a Student ID or Name to search.");

            } else {

                ProfileDAO dao = new ProfileDAO();

                List<ProfileBean> profiles =
                        dao.searchProfiles(keyword);

                request.setAttribute("profiles", profiles);
                request.setAttribute("keyword", keyword);

                if (profiles.isEmpty()) {
                    request.setAttribute("error",
                            "No matching profiles found.");
                }
            }

        } catch (SQLException e) {

            log("Error searching profiles", e);

            request.setAttribute("profiles",
                    new ArrayList<>());

            request.setAttribute("error",
                    "Unable to search profile records.");
        }

        request.getRequestDispatcher("viewProfiles.jsp")
                .forward(request, response);
    }
}