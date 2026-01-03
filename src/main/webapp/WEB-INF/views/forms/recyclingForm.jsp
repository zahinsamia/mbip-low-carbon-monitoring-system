<%@ page import="com.utm.ip.mbipweb.mbip56.models.user.User" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.sql.Timestamp" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login_page_style.css">
  <title>Recycling Data Submission Form</title>
  <style>
    html, body {
      background: none !important;
    }
  </style>
</head>
<body>
  <div class="wrapper">
      <form id="RecyclingForm" method="POST" action="/Recycling/addRecycling">
          <h1>Environment Management System - Recycling Data Submission</h1>
          <% 
              User user = (User) session.getAttribute("user");
              int userId = user != null ? user.getUserId() : -1; // Use -1 or another default value if user is null
              SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
              String currentDate = dateFormat.format(new Date());
          %>
          <input type="hidden" name="userID" value="<%=userId%>">
          <input type="hidden" name="dateRecorded" value="<%=currentDate%>">
          
          <label for="month">Select Month:</label>
          <select name="month" id="month" required>
              <option value="January">January</option>
              <option value="February">February</option>
              <option value="March">March</option>
              <option value="April">April</option>
              <option value="May">May</option>
              <option value="June">June</option>
              <!-- Additional months as needed -->
          </select><br><br>
  
          <label for="recycledMaterialWeight">Recycled Material Weight (kg):</label>
          <input type="number" name="recycledMaterialWeight" id="recycledMaterialWeight" placeholder="Weight of Recycled Material (kg)" required><br><br>
  
          <button type="submit" class="btn">Submit Recycling Data</button>
      </form>
  </div>
</body>
</html>
