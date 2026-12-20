package com.p12.main.beans;
//student bean class

public class P5_StudentBeanClassForBeanCreatnUsgXMLConfig {


    private int rollNo;

    private String name;
    private String branch;

    private String div;
    //===============================================
    // SETTER METHODS
    //===============================================

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setDiv(String div) {
        this.div = div;
    }

    //===============================================
    // DISPLAY METHOD
    //===============================================

    public void display() {

        System.out.println("Student Details");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Branch  : " + branch);
        System.out.println("Division: " + div);
    }
}
