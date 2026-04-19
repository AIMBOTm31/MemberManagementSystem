package com.member.servlet;

import com.member.dao.MemberDAO;
import com.member.model.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class ViewMembersServlet extends HttpServlet {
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
        
        if ("Leader".equals(role)) {
            // Leader sees all members
            List<Member> members = memberDAO.getAllMembers();
            request.setAttribute("members", members);
            request.setAttribute("isLeader", true);
        } else {
            // Member sees only their own info
            Member member = memberDAO.getMemberByUid(loggedInUid);
            request.setAttribute("member", member);
            request.setAttribute("isLeader", false);
        }
        
        request.getRequestDispatcher("viewMembers.jsp").forward(request, response);
    }
}