<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Member</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            max-width: 500px;
            width: 90%;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            border-bottom: 2px solid #28a745;
            padding-bottom: 10px;
            margin-bottom: 20px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        input[type="text"],
        input[type="tel"],
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
            box-sizing: border-box;
        }
        input:focus, select:focus {
            outline: none;
            border-color: #28a745;
            box-shadow: 0 0 5px rgba(40, 167, 69, 0.3);
        }
        button {
            width: 100%;
            padding: 12px;
            background: #28a745;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
            margin-top: 10px;
            transition: background 0.3s;
        }
        button:hover {
            background: #218838;
        }
        .back-btn {
            background: #6c757d;
            margin-top: 10px;
        }
        .back-btn:hover {
            background: #5a6268;
        }
        .error {
            color: #dc3545;
            margin-top: 15px;
            text-align: center;
            padding: 10px;
            background: #f8d7da;
            border-radius: 5px;
        }
        .info {
            background: #d1ecf1;
            color: #0c5460;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 20px;
            font-size: 14px;
        }
        .required:after {
            content: " *";
            color: red;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>➕ Add New Member</h2>
        
        <% if(request.getAttribute("error") != null) { %>
            <div class="error">❌ <%= request.getAttribute("error") %></div>
        <% } %>
        
        <div class="info">
            <strong>ℹ️ Note:</strong> UID must be unique and cannot be changed later.
            <br>Suggested UID: <strong>${suggestedUid}</strong>
        </div>
        
        <form action="addMember" method="post">
            <div class="form-group">
                <label for="uid" class="required">UID:</label>
                <input type="number" id="uid" name="uid" value="${suggestedUid}" required>
                <small style="color: #666; font-size: 12px;">Unique numeric ID (cannot be changed later)</small>
            </div>
            
            <div class="form-group">
                <label for="name" class="required">Name:</label>
                <input type="text" id="name" name="name" required>
            </div>
            
            <div class="form-group">
                <label for="role" class="required">Role:</label>
                <select id="role" name="role" required>
                    <option value="Member">Member</option>
                    <option value="Officer">Officer</option>
                    <option value="Leader">Leader</option>
                </select>
            </div>
            
            <div class="form-group">
                <label for="phoneNo">Phone Number:</label>
                <input type="tel" id="phoneNo" name="phoneNo" placeholder="+1234567890">
                <small style="color: #666; font-size: 12px;">Optional</small>
            </div>
            
            <div class="form-group">
                <label for="instaId">Instagram ID:</label>
                <input type="text" id="instaId" name="instaId" placeholder="@username">
                <small style="color: #666; font-size: 12px;">Optional</small>
            </div>
            
            <button type="submit">✅ Add Member</button>
            <button type="button" class="back-btn" onclick="location.href='viewMembers'">↩️ Cancel</button>
        </form>
    </div>
</body>
</html>