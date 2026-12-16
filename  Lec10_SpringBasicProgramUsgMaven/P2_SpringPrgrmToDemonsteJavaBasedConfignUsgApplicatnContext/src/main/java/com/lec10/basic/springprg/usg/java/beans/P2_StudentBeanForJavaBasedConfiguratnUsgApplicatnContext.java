package com.lec10.basic.springprg.usg.java.beans;

// student bean class
public class P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext {

    private String name;
    private int rollNo;
    private String branch;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void display() {
        System.out.println("Student Name : " + name);
        System.out.println("Student Roll No : " + rollNo);
        System.out.println("Student Branch : " + branch);
    }
}