<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login_page_style.css">
  <title>Water Data Submission Form</title>
</head>
<body>
    <div class="wrapper">
        <form id="WaterForm" method="POST" action="/inputform/addWater">
          <h1>LCS PANTAU SYSTEM - WATER DATA SUBMISSION</h1>
          <div class="input-box">
            <input type="text" name="userID" id="userID" placeholder="User ID" required>
          </div>
          <div class="input-box">
            <input type="date" name="dateRecorded" id="dateRecorded" required>
          </div>
          <div class="input-box">
            <input type="number" name="waterConsumption" id="waterUsage" placeholder="Water Usage (Liters)" required>
          </div>
          <button type="submit" class="btn">Submit Water Data</button>
        </form>
    </div>
</body>
</html>
