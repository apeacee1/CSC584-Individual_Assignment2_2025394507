<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Personal Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="form-header">
    <h1>My Personal Profile</h1>
    <img src="Images/Profile Icon.png"
         alt="Profile Icon"
         class="profile-icon">
    </div>
    
    
    <% if (request.getAttribute("message") != null) { %>
        <p>
            <strong>Status:</strong>
            <%= escapeHtml(request.getAttribute("message")) %>
        </p>
    <% } %>


    <p><strong>Name:</strong>
        <%= escapeHtml(request.getAttribute("name")) %>
    </p>

    <p><strong>Student ID:</strong>
        <%= escapeHtml(request.getAttribute("studentId")) %>
    </p>

    <p><strong>Program:</strong>
        <%= escapeHtml(request.getAttribute("programme")) %>
    </p>

    <p><strong>Email:</strong>
        <%= escapeHtml(request.getAttribute("email")) %>
    </p>

    <p><strong>Hobbies:</strong>
        <%= escapeHtml(request.getAttribute("hobbies")) %>
    </p>

    <p><strong>About Me:</strong></p>
    <p style="white-space: pre-wrap;"><%= escapeHtml(request.getAttribute("introduction")) %></p>

    <a href="index.html">Back to Form</a>
    
    <a href="viewProfiles">View All Profiles</a>

</body>
</html>