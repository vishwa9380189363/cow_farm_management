<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelLayer.Cow" %>
<%@ page import="modelLayer.HealthRecord" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cow Management</title>
</head>
<body>
    <h2>All Cows</h2>
    <table border="1">
        <tr><th>ID</th><th>Name</th><th>Breed</th></tr>
        <%
            List<Cow> cows = (List<Cow>) request.getAttribute("cows");
            if (cows != null && !cows.isEmpty()) {
                for (Cow cow : cows) {
        %>
        <tr>
            <td><%= cow.getCowId() %></td>
            <td><%= cow.getName() %></td>
            <td><%= cow.getBreed() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="3">No cows found.</td></tr>
        <%
            }
        %>
    </table>

    <h3>Add New Cow</h3>
    <form method="post" action="cow">
        <input type="hidden" name="action" value="add" />
        Name: <input type="text" name="name" required /><br/>
        Breed: <input type="text" name="breed" required /><br/>
        <input type="submit" value="Add Cow" />
    </form>
</body>
</html>