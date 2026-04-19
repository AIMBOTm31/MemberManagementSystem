package com.member.servlet;

import com.member.dao.MemberDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class RemoveMemberServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MemberDAO memberDAO = new MemberDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("uid") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String role = (String) session.getAttribute("role");
        
        // Only Leader can remove members
        if (!"Leader".equals(role)) {
            response.sendRedirect("viewMembers");
            return;
        }
        
        String uidParam = request.getParameter("uid");
        if (uidParam != null && !uidParam.isEmpty()) {
            try {
                long uid = Long.parseLong(uidParam);
                Long loggedInUid = (Long) session.getAttribute("uid");
                
                // Prevent leader from removing themselves
                if (uid == loggedInUid) {
                    response.sendRedirect("viewMembers?error=cannotRemoveSelf");
                    return;
                }
                
                boolean removed = memberDAO.removeMember(uid);
                if (removed) {
                    response.sendRedirect("viewMembers?success=removed");
                } else {
                    response.sendRedirect("viewMembers?error=removeFailed");
                }
            } catch (NumberFormatException e) {
                response.sendRedirect("viewMembers?error=invalidUid");
            }
        } else {
            response.sendRedirect("viewMembers");
        }
    }
}