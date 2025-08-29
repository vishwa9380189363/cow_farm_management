<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="modelLayer.Cow" %>
<%@ page import="modelLayer.Breeding" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Breeding Records</title>
</head>
<body>
    <h2>Breeding Records</h2>
    <table border="1">
        <tr><th>ID</th><th>Cow ID</th><th>Mate ID</th><th>Date</th><th>Offspring</th></tr>
        <%
            List<Breeding> events = (List<Breeding>) request.getAttribute("events");
            if (events != null && !events.isEmpty()) {
                for (Breeding event : events) {
        %>
        <tr>
            <td><%= event.getBreedingId() %></td>
            <td><%= event.getCowId() %></td>
            <td><%= event.getMateId() %></td>
            <td><%= event.getBreedingDate() %></td>
            <td><%= event.getOffspringCount() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr><td colspan="5">No breeding records found.</td></tr>
        <%
            }
        %>
    </table>

    <h3>Add Breeding Record</h3>
    <form method="post" action="breeding">
        <input type="hidden" name="action" value="add" />
        Cow ID: <input type="number" name="cowId" required /><br/>
        Mate ID: <input type="number" name="mateId" required /><br/>
        Breeding Date: <input type="date" name="date" required /><br/>
        Offspring Count: <input type="number" name="offspringCount" required /><br/>
        <input type="submit" value="Add Record" />
    </form>
</body>
</html>