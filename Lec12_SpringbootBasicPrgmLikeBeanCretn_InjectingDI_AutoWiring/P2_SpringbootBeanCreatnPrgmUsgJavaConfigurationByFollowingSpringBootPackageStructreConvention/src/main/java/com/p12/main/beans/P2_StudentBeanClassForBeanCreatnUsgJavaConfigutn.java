package com.p12.main.beans;
// student bean class
public class P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn {

    private String name;
    private int rollno;
    private String div;
    private String branch;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getDiv() {
        return div;
    }

    public void setDiv(String div) {
        this.div = div;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void display() {
        System.out.println("Student Name : " + name);
        System.out.println("Student Roll No : " + rollno);
        System.out.println("Student Division : " + div);
        System.out.println("Student Branch : " + branch);
    }
}