package com.member.dao;

import com.member.db.DatabaseConnection;
import com.member.model.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    
    // Get member by UID
    public Member getMemberByUid(long uid) {
        String sql = "SELECT uid, name, role, phone_no, insta_id, name_changed FROM members WHERE uid = ? AND is_active = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, uid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Member member = new Member();
                member.setUid(rs.getLong("uid"));
                member.setName(rs.getString("name"));
                member.setRole(rs.getString("role"));
                member.setPhoneNo(rs.getString("phone_no"));
                member.setInstaId(rs.getString("insta_id"));
                member.setNameChanged(rs.getBoolean("name_changed"));
                return member;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all members (for Leader)
    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT uid, name, role, phone_no, insta_id FROM members WHERE is_active = 1 ORDER BY uid";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Member member = new Member();
                member.setUid(rs.getLong("uid"));
                member.setName(rs.getString("name"));
                member.setRole(rs.getString("role"));
                member.setPhoneNo(rs.getString("phone_no"));
                member.setInstaId(rs.getString("insta_id"));
                members.add(member);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return members;
    }
    
    // Update member details
    public boolean updateMember(Member member, boolean isNameChanged) {
        String sql = "UPDATE members SET name = ?, phone_no = ?, insta_id = ?";
        if (isNameChanged) {
            sql += ", name_changed = 1";
        }
        sql += " WHERE uid = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getPhoneNo());
            pstmt.setString(3, member.getInstaId());
            pstmt.setLong(4, member.getUid());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Check member role
    public String getMemberRole(long uid) {
        String sql = "SELECT role FROM members WHERE uid = ? AND is_active = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, uid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // ADD NEW MEMBER
    public boolean addMember(Member member) {
        String sql = "INSERT INTO members (uid, name, role, phone_no, insta_id, is_active, name_changed) VALUES (?, ?, ?, ?, ?, 1, 0)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, member.getUid());
            pstmt.setString(2, member.getName());
            pstmt.setString(3, member.getRole());
            pstmt.setString(4, member.getPhoneNo());
            pstmt.setString(5, member.getInstaId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry error
                return false; // UID already exists
            }
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // REMOVE MEMBER (Soft delete - set is_active to 0)
    public boolean removeMember(long uid) {
        String sql = "UPDATE members SET is_active = 0 WHERE uid = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, uid);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Check if UID already exists
    public boolean uidExists(long uid) {
        String sql = "SELECT COUNT(*) FROM members WHERE uid = ? AND is_active = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, uid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get next available UID (simple approach - max uid + 1)
    public long getNextUid() {
        String sql = "SELECT MAX(uid) FROM members";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getLong(1) + 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis(); // Fallback to timestamp
    }
}