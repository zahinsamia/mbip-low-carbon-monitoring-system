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
  <title>Electricity Data Submission Form</title>
  <style>
    html, body {
      background: none !important;
    }
  </style>
</head>


<body>
  <div class="wrapper">
      <!-- Update the action to your submission endpoint -->
      <form id="ElectricityForm" method="POST" action="/Electricity/addElectricity">
          <h1>LCS PANTAU SYSTEM - ELECTRICITY DATA SUBMISSION</h1>
          
          <%-- Assuming `userSession` contains user information after login --%>
          <% 
              User user = (User) session.getAttribute("user");
              int userId = user != null ? user.getUserId() : -1; // Use -1 or another default value if user is null
              SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
              String currentTimestamp = dateFormat.format(new Date());
          %>
          <input type="hidden" name="userID" value="<%=userId%>">
          <input type="hidden" name="dateRecorded" value="<%=currentTimestamp%>">
          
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
  
          <label for="electricityConsumption">Electricity Consumption Value (kWh):</label>
          <input type="number" name="electricityConsumption" id="electricityConsumption" placeholder="Electricity Usage (kWh)" required><br><br>
  
          <button type="submit" class="btn">Submit Electricity Data</button>
      </form>
  </div>
  </body>
</html>





<!-- <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login_page_style.css">
  <title>Electricity Data Submission Form</title>
  <style>
    html, body {
      background: none !important;
    }
  </style>
</head>
<body>
    <div class="wrapper">
        <form id="ElectricityForm" method="POST" action="/inputform/addElectricity">
          <h1>LCS PANTAU SYSTEM - ELECTRICITY DATA SUBMISSION</h1>
          <div class="input-box">
            <input type="text" name="userID" id="userID" placeholder="User ID" required>
          </div>
          <div class="input-box">
            <input type="date" name="dateRecorded" id="dateRecorded" required>
          </div>    
          <div class="input-box">
            <input type="number" name="electricityConsumption" id="electricityUsage" placeholder="Electricity Usage (kWh)" required>
          </div>
          <button type="submit" class="btn">Submit Electricity Data</button>
        </form>
    </div>
</body>
</html> -->
