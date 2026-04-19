<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Member Details</title>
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
            border-bottom: 2px solid #667eea;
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
        input[type="tel"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 16px;
            box-sizing: border-box;
        }
        input[readonly] {
            background-color: #f5f5f5;
            color: #666;
        }
        button {
            width: 100%;
            padding: 12px;
            background: #667eea;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
            margin-top: 10px;
            transition: background 0.3s;
        }
        button:hover {
            background: #5a67d8;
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
        <h2>Edit Member Details</h2>
        
        <% if(request.getParameter("error") != null) { %>
            <div class="error">
                Update failed! Please try again.
            </div>
        <% } %>
        
        <div class="info">
            <strong>Note:</strong> Changing your name will be tracked in the system.
        </div>
        
        <form action="editMember" method="post">
            <input type="hidden" name="uid" value="${member.uid}">
            
            <div class="form-group">
                <label class="required">UID:</label>
                <input type="text" value="${member.uid}" readonly disabled>
                <small style="color: #666; font-size: 12px;">UID cannot be changed</small>
            </div>
            
            <div class="form-group">
                <label for="name" class="required">Name:</label>
                <input type="text" id="name" name="name" value="${member.name}" required>
            </div>
            
            <div class="form-group">
                <label for="phoneNo">Phone Number:</label>
                <input type="tel" id="phoneNo" name="phoneNo" value="${member.phoneNo}" 
                       pattern="[0-9+\-\s]+" placeholder="+1234567890">
                <small style="color: #666; font-size: 12px;">Format: +1234567890 or 1234567890</small>
            </div>
            
            <div class="form-group">
                <label for="instaId">Instagram ID:</label>
                <input type="text" id="instaId" name="instaId" value="${member.instaId}" 
                       placeholder="@username">
                <small style="color: #666; font-size: 12px;">Enter your Instagram username (with or without @)</small>
            </div>
            
            <button type="submit">Update Member</button>
            <button type="button" class="back-btn" onclick="location.href='viewMembers'">Cancel</button>
        </form>
    </div>
</body>
</html>