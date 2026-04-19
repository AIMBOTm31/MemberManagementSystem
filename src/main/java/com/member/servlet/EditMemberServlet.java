package com.member.servlet;

import com.member.dao.MemberDAO;
import com.member.model.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class EditMemberServlet extends HttpServlet {
    private MemberDAO memberDAO = new MemberDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("uid") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String role = (String) session.getAttribute("role");
        Long loggedInUid = (Long) session.getAttribute("uid");
        String editUidParam = request.getParameter("uid");
        
        Member memberToEdit = null;
        
        try {
            if (editUidParam != null && !editUidParam.isEmpty()) {
                long editUid = Long.parseLong(editUidParam);
                // Check permission
                if ("Leader".equals(role) || editUid == loggedInUid) {
                    memberToEdit = memberDAO.getMemberByUid(editUid);
                }
            } else if (!"Leader".equals(role)) {
                memberToEdit = memberDAO.getMemberByUid(loggedInUid);
            }
            
            if (memberToEdit != null) {
                request.setAttribute("member", memberToEdit);
                request.getRequestDispatcher("editMember.jsp").forward(request, response);
            } else {
                response.sendRedirect("viewMembers");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("viewMembers");
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("uid") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String role = (String) session.getAttribute("role");
        Long loggedInUid = (Long) session.getAttribute("uid");
        
        long editUid = Long.parseLong(request.getParameter("uid"));
        String name = request.getParameter("name");
        String phoneNo = request.getParameter("phoneNo");
        String instaId = request.getParameter("instaId");
        
        // Check permission
        if ("Leader".equals(role) || editUid == loggedInUid) {
            Member oldMember = memberDAO.getMemberByUid(editUid);
            boolean isNameChanged = !oldMember.getName().equals(name);
            
            Member member = new Member(editUid, name, role, phoneNo, instaId);
            boolean updated = memberDAO.updateMember(member, isNameChanged);
            
            if (updated) {
                response.sendRedirect("viewMembers?success=updated");
            } else {
                response.sendRedirect("editMember?uid=" + editUid + "&error=failed");
            }
        } else {
            response.sendRedirect("viewMembers");
        }
    }
}