package com.profile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/testConnection")
public class TestConnectionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            try (Connection conn =
                    new ProfileDAO().getConnection()) {

                out.println("<h2>Database Connected Successfully!</h2>");
                out.println("<p>StudentProfilesDB is connected.</p>");

            } catch (SQLException e) {

                log("Database connection failed", e);

                out.println("<h2>Database Connection Failed!</h2>");
                out.println("<p>Check the GlassFish server log.</p>");
            }
        }
    }
}
