package com.p12.main.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class P6_StudentBeanClass {

    private int rollNo;
    private String name;
    private String branch;
    private String div;

    @Autowired
    private P6_AddressBeanClass address;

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

    public void setAddress(P6_AddressBeanClass address) {
    	System.out.println("called");
        this.address = address;
    }

    public void display() {
        System.out.println("Student Details");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Branch  : " + branch);
        System.out.println("Division: " + div);

        System.out.println("Address:"+address);

    }
}