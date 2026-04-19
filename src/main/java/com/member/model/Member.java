package com.member.model;

public class Member {
    private long uid;
    private String name;
    private String role;
    private boolean isActive;
    private boolean nameChanged;
    private String phoneNo;
    private String instaId;
    private String joinDate;
    
    // Constructors
    public Member() {}
    
    public Member(long uid, String name, String role, String phoneNo, String instaId) {
        this.uid = uid;
        this.name = name;
        this.role = role;
        this.phoneNo = phoneNo;
        this.instaId = instaId;
    }
    
    // Getters and Setters
    public long getUid() { return uid; }
    public void setUid(long uid) { this.uid = uid; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public boolean isIsActive() { return isActive; }
    public void setIsActive(boolean isActive) { this.isActive = isActive; }
    
    public boolean isNameChanged() { return nameChanged; }
    public void setNameChanged(boolean nameChanged) { this.nameChanged = nameChanged; }
    
    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    
    public String getInstaId() { return instaId; }
    public void setInstaId(String instaId) { this.instaId = instaId; }
    
    public String getJoinDate() { return joinDate; }
    public void setJoinDate(String joinDate) { this.joinDate = joinDate; }
}