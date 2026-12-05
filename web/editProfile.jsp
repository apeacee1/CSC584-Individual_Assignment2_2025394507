<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
    ProfileBean profile =
            (ProfileBean) request.getAttribute("profile");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Student Profile</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .edit-container {
            max-width: 650px;
            margin: 30px auto;
            padding: 25px;
            background: white;
            border-radius: 10px;
        }

        .edit-container h1 {
            color: #172554;
            text-align: center;
        }

        .edit-container label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }

        .edit-container input,
        .edit-container textarea {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
        }

        .edit-container textarea {
            min-height: 100px;
            resize: vertical;
        }

        .edit-container button {
            margin-top: 20px;
            padding: 12px 20px;
            background: #172554;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .edit-container a {
            margin-left: 10px;
        }
    </style>
</head>

<body>

<div class="edit-container">

    <h1>Edit Student Profile</h1>

    <% if (request.getAttribute("error") != null) { %>

        <p>
            <%= escapeHtml(request.getAttribute("error")) %>
        </p>

        <a href="viewProfiles">Back to Profiles</a>

    <% } else if (profile != null) { %>

        <form action="updateProfile" method="post">

            <input type="hidden"
                   name="studentID"
                   value="<%= escapeHtml(profile.getStudentID()) %>">

            <label>Student ID</label>
            <input type="text"
                   value="<%= escapeHtml(profile.getStudentID()) %>"
                   disabled>

            <label>Name</label>
            <input type="text"
                   name="name"
                   value="<%= escapeHtml(profile.getName()) %>"
                   required>

            <label>Programme</label>
            <input type="text"
                   name="programme"
                   value="<%= escapeHtml(profile.getProgramme()) %>"
                   required>

            <label>Email</label>
            <input type="email"
                   name="email"
                   value="<%= escapeHtml(profile.getEmail()) %>"
                   required>

            <label>Hobbies</label>
            <input type="text"
                   name="hobbies"
                   value="<%= escapeHtml(profile.getHobbies()) %>"
                   required>

            <label>Introduction</label>
            <textarea name="introduction"
                      required><%= escapeHtml(profile.getIntroduction()) %></textarea>

            <button type="submit">Update Profile</button>

            <a href="viewProfiles">Cancel</a>

        </form>

    <% } %>

</div>

</body>
</html>