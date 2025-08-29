<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelLayer.Cow" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cow Info</title>
    <style>
        table {
            border-collapse: collapse;
            width: 60%;
            margin-bottom: 20px;
        }
        th, td {
            padding: 8px 12px;
            border: 1px solid #333;
            text-align: left;
        }
        h2, h3 {
            font-family: Arial, sans-serif;
        }
    </style>
</head>
<body>

    <h2>All Cows</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Breed</th>
        </tr>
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
        <tr>
            <td colspan="3">No cows found.</td>
        </tr>
        <% } %>
    </table>

    <h3>Add New Cow</h3>
    <form method="post" action="cow">
        <input type="hidden" name="action" value="add" />
        <label>Name:</label>
        <input type="text" name="name" required /><br/><br/>
        <label>Breed:</label>
        <input type="text" name="breed" required /><br/><br/>
        <input type="submit" value="Add Cow" />
    </form>

</body>
</html>