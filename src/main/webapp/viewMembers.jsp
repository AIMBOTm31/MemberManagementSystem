<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Member List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background: #f4f4f4;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
        }
        h2 {
            color: #333;
            border-bottom: 2px solid #667eea;
            padding-bottom: 10px;
        }
        .header-actions {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }
        .add-btn {
            background: #28a745;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 5px;
            display: inline-block;
        }
        .add-btn:hover {
            background: #218838;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background: #667eea;
            color: white;
        }
        tr:hover {
            background: #f5f5f5;
        }
        .edit-btn {
            background: #ffc107;
            color: #333;
            padding: 5px 10px;
            text-decoration: none;
            border-radius: 3px;
            margin-right: 5px;
        }
        .edit-btn:hover {
            background: #e0a800;
        }
        .remove-btn {
            background: #dc3545;
            color: white;
            padding: 5px 10px;
            text-decoration: none;
            border-radius: 3px;
            cursor: pointer;
        }
        .remove-btn:hover {
            background: #c82333;
        }
        .logout-btn {
            background: #dc3545;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 5px;
        }
        .message {
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 5px;
        }
        .success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        .button-group {
            display: flex;
            gap: 10px;
            justify-content: flex-end;
        }
    </style>
    <script>
        function confirmRemove(uid, name) {
            return confirm("Are you sure you want to remove member: " + name + " (UID: " + uid + ")?\n\nThis action cannot be undone!");
        }
    </script>
</head>
<body>
    <div class="container">
        <div class="header-actions">
            <h2>Member Management System</h2>
            <div>
                <a href="login.jsp" class="logout-btn">🚪 Logout</a>
            </div>
        </div>
        
        <p>Welcome! Role: <strong>${sessionScope.role}</strong></p>
        
        <!-- Success/Error Messages -->
        <% if(request.getParameter("success") != null) { 
            String successMsg = request.getParameter("success");
            if("added".equals(successMsg)) { %>
                <div class="message success">✅ Member added successfully!</div>
            <% } else if("updated".equals(successMsg)) { %>
                <div class="message success">✅ Member details updated successfully!</div>
            <% } else if("removed".equals(successMsg)) { %>
                <div class="message success">✅ Member removed successfully!</div>
            <% } 
        } %>
        
        <% if(request.getParameter("error") != null) { 
            String errorMsg = request.getParameter("error");
            if("cannotRemoveSelf".equals(errorMsg)) { %>
                <div class="message error">⚠️ You cannot remove yourself as Leader!</div>
            <% } else if("removeFailed".equals(errorMsg)) { %>
                <div class="message error">❌ Failed to remove member!</div>
            <% } else if("invalidUid".equals(errorMsg)) { %>
                <div class="message error">❌ Invalid UID!</div>
            <% } 
        } %>
        
        <!-- Add Member Button (Only for Leader) -->
        <c:if test="${isLeader}">
            <div style="margin-bottom: 20px;">
                <a href="addMember" class="add-btn">➕ Add New Member</a>
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${isLeader}">
                <h3>All Members</h3>
                <table>
                    <thead>
                        <tr>
                            <th>UID</th>
                            <th>Name</th>
                            <th>Phone No</th>
                            <th>Instagram ID</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${members}" var="member">
                            <tr>
                                <td>${member.uid}</td>
                                <td>${member.name}</td>
                                <td>${member.phoneNo}</td>
                                <td>${member.instaId}</td>
                                <td class="button-group">
                                    <a href="editMember?uid=${member.uid}" class="edit-btn">✏️ Edit</a>
                                    <a href="removeMember?uid=${member.uid}" 
                                       class="remove-btn" 
                                       onclick="return confirmRemove(${member.uid}, '${member.name}')">🗑️ Remove</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <h3>Your Information</h3>
                <table>
                    <thead>
                        <tr>
                            <th>UID</th>
                            <th>Name</th>
                            <th>Phone No</th>
                            <th>Instagram ID</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>${member.uid}</td>
                            <td>${member.name}</td>
                            <td>${member.phoneNo}</td>
                            <td>${member.instaId}</td>
                            <td>
                                <a href="editMember" class="edit-btn">✏️ Edit</a>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>