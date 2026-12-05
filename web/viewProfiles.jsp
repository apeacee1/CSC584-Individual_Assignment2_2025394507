<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.profile.ProfileBean"%>

<%!
    public String escapeHtml(Object value) {
        if (value == null) return "";

        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<ProfileBean> profiles =
            (List<ProfileBean>) request.getAttribute("profiles");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>View All Profiles</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .table-container {
            width: 95%;
            margin: 30px auto;
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }

        th {
            background-color: #172554;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f4f8;
        }
        
        /* SCROLLABLE TABLE */
        .table-scroll {
            max-height: 450px;
            overflow-y: auto;
            overflow-x: auto;
            margin-top: 15px;
        }

        /* KEEP TABLE HEADER VISIBLE */
        .table-scroll th {
            position: sticky;
            top: 0;
            z-index: 2;
            background-color: #172554;
        }
    </style>
</head>

<body class="profiles-page">

    <div class="table-container">

        <h1>All Student Profiles</h1>
        
        <% if (request.getAttribute("message") != null) { %>
            <p>
                <strong>
                    <%= escapeHtml(request.getAttribute("message")) %>
                </strong>
            </p>
        <% } %>
        
        <form action="searchProfile" method="get"
              style="margin-bottom: 20px;">

            <input type="text"
                   name="keyword"
                   placeholder="Enter Student ID or Name"
                   value="<%= escapeHtml(request.getAttribute("keyword")) %>"
                   required>

           <button type="submit" class="search-filter-button">
                Search
           </button>
            
           <a href="viewProfiles">View All Profiles</a>


        </form>
                   
        
        
        <form action="filterProfiles" method="get"
              style="margin-bottom: 20px;">

            <div class="filter-input-group">

                <select name="filterBy" required>

                    <option value="">Select Filter</option>

                    <option value="programme"
                        <%= "programme".equals(request.getAttribute("filterBy"))
                                ? "selected" : "" %>>
                        Programme
                    </option>

                    <option value="hobbies"
                        <%= "hobbies".equals(request.getAttribute("filterBy"))
                                ? "selected" : "" %>>
                        Hobbies
                    </option>

                </select>

                <input type="text"
                       name="keyword"
                       placeholder="Enter Programme or Hobbies"
                       value="<%= escapeHtml(request.getAttribute("filterKeyword")) %>"
                       required>

            </div>

            <button type="submit" class="search-filter-button">
                Filter
            </button>

            <a href="viewProfiles">Clear Filter</a>

        </form>


        <% if (request.getAttribute("error") != null) { %>

            <p>
                <%= escapeHtml(request.getAttribute("error")) %>
            </p>

        <% } else if (profiles == null || profiles.isEmpty()) { %>

            <p>No profile records found.</p>

        <% } else { %>

        <div class="table-scroll">
            <table>
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Introduction</th>
                    <th>Action</th>
                </tr>

                <% for (ProfileBean profile : profiles) { %>

                    <tr>
                        <td><%= escapeHtml(profile.getStudentID()) %></td>
                        <td><%= escapeHtml(profile.getName()) %></td>
                        <td><%= escapeHtml(profile.getProgramme()) %></td>
                        <td><%= escapeHtml(profile.getEmail()) %></td>
                        <td><%= escapeHtml(profile.getHobbies()) %></td>
                        <td><%= escapeHtml(profile.getIntroduction()) %></td>
                        
                        
                        
                        <td>
                            <a class="action-button edit-button"
                               href="editProfile?studentID=<%= java.net.URLEncoder.encode(profile.getStudentID(), "UTF-8") %>">
                                Edit
                            </a>

                            <form action="deleteProfile" method="post"
                                  style="display: inline; margin: 0;"
                                  onsubmit="return confirm('Are you sure you want to delete this profile?');">

                                <input type="hidden"
                                       name="studentID"
                                       value="<%= escapeHtml(profile.getStudentID()) %>">

                                <button type="submit" class="action-button delete-button">
                                    Delete
                                </button>

                            </form>
                        </td>

                    </tr>

                <% } %>

            </table>
                
        </div>

        <% } %>

        <br>
        <a href="index.html">Back to Form</a>
        
    </div>

</body>
</html>