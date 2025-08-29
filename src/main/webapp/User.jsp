<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelLayer.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Management</title>
</head>
<body>
    <h2>All Users</h2>
    <table border="1">
        <tr><th>ID</th><th>Username</th><th>Role</th></tr>
        <%
            List<User> users = (List<User>) request.getAttribute("users");
            if (users != null && !users.isEmpty()) {
                for (User user : users) {
        %>
        <tr>
            <td><%= user.getUserId() %></td>
            <td><%= user.getUsername() %></td>
            <td><%= user.getRole() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="3">No users found.</td></tr>
        <%
            }
        %>
    </table>

    <h3>Add New User</h3>
    <form method="post" action="user">
        <input type="hidden" name="action" value="add" />
        Username: <input type="text" name="username" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        Role: 
        <select name="role">
            <option value="admin">Admin</option>
            <option value="vet">Vet</option>
            <option value="farmer">Farmer</option>
        </select><br/>
        <input type="submit" value="Add User" />
    </form>
</body>
</html>