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

@WebServlet("/filterProfiles")
public class FilterProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String filterBy = request.getParameter("filterBy");
        String keyword = request.getParameter("keyword");

        try {

            if (filterBy == null || keyword == null
                    || keyword.trim().isEmpty()) {

                request.setAttribute("profiles",
                        new ArrayList<>());

                request.setAttribute("error",
                        "Please select a filter and enter a keyword.");

            } else {

                ProfileDAO dao = new ProfileDAO();

                List<ProfileBean> profiles =
                        dao.filterProfiles(filterBy, keyword);

                request.setAttribute("profiles", profiles);
                request.setAttribute("filterBy", filterBy);
                request.setAttribute("filterKeyword", keyword);

                if (profiles.isEmpty()) {
                    request.setAttribute("error",
                            "No matching profiles found.");
                }
            }

        } catch (SQLException e) {

            log("Error filtering profiles", e);

            request.setAttribute("profiles",
                    new ArrayList<>());

            request.setAttribute("error",
                    "Unable to filter profile records.");
        }

        request.getRequestDispatcher("viewProfiles.jsp")
                .forward(request, response);
    }
}