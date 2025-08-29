<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelLayer.FeedInventory" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Feed Inventory</title>
</head>
<body>
    <h2>Feed Inventory</h2>
    <table border="1">
        <tr><th>ID</th><th>Type</th><th>Quantity (kg)</th></tr>
        <%
            List<FeedInventory> inventory = (List<FeedInventory>) request.getAttribute("inventory");
            if (inventory != null) {
                for (FeedInventory feed : inventory) {
        %>
        <tr>
            <td><%= feed.getFeedId() %></td>
            <td><%= feed.getFeedType() %></td>
            <td><%= feed.getQuantityKg() %></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="3">No feed inventory found.</td></tr>
        <% } %>
    </table>

    <h3>Add Feed Stock</h3>
    <form method="post" action="feed">
        <input type="hidden" name="action" value="add" />
        Type: <input type="text" name="feedType" /><br/>
        Quantity (kg): <input type="number" name="quantity" /><br/>
        <input type="submit" value="Add Feed" />
    </form>
</body>
</html>