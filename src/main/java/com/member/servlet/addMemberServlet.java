package com.member.servlet;

import com.member.dao.MemberDAO;
import com.member.model.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AddMemberServlet extends HttpServlet {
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
        
        // Only Leader can access add member page
        if (!"Leader".equals(role)) {
            response.sendRedirect("viewMembers");
            return;
        }
        
        // Suggest next available UID
        long nextUid = memberDAO.getNextUid();
        request.setAttribute("suggestedUid", nextUid);
        request.getRequestDispatcher("addMember.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("uid") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String role = (String) session.getAttribute("role");
        
        // Only Leader can add member
        if (!"Leader".equals(role)) {
            response.sendRedirect("viewMembers");
            return;
        }
        
        try {
            long uid = Long.parseLong(request.getParameter("uid"));
            String name = request.getParameter("name");
            String role_ = request.getParameter("role");
            String phoneNo = request.getParameter("phoneNo");
            String instaId = request.getParameter("instaId");
            
            // Check if UID already exists
            if (memberDAO.uidExists(uid)) {
                request.setAttribute("error", "UID already exists! Please use a different UID.");
                request.setAttribute("suggestedUid", memberDAO.getNextUid());
                request.getRequestDispatcher("addMember.jsp").forward(request, response);
                return;
            }
            
            Member member = new Member(uid, name, role_, phoneNo, instaId);
            boolean added = memberDAO.addMember(member);
            
            if (added) {
                response.sendRedirect("viewMembers?success=added");
            } else {
                request.setAttribute("error", "Failed to add member. Please try again.");
                request.setAttribute("suggestedUid", memberDAO.getNextUid());
                request.getRequestDispatcher("addMember.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid UID format!");
            request.setAttribute("suggestedUid", memberDAO.getNextUid());
            request.getRequestDispatcher("addMember.jsp").forward(request, response);
        }
    }
}