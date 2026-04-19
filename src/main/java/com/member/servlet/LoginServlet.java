package com.member.servlet;

import com.member.dao.MemberDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private MemberDAO memberDAO = new MemberDAO();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String uidParam = request.getParameter("uid");
        
        try {
            long uid = Long.parseLong(uidParam);
            String role = memberDAO.getMemberRole(uid);
            
            if (role != null) {
                HttpSession session = request.getSession();
                session.setAttribute("uid", uid);
                session.setAttribute("role", role);
                response.sendRedirect("viewMembers");
            } else {
                request.setAttribute("error", "Invalid UID or Member not found!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Please enter a valid UID!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}