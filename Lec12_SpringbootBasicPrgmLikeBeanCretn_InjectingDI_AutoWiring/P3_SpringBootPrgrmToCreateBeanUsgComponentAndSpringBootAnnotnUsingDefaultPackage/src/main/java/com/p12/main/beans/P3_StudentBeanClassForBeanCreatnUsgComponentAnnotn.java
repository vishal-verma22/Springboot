package com.p12.main.beans;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//student bean class

@Component("studObj1")
public class P3_StudentBeanClassForBeanCreatnUsgComponentAnnotn {

	@Value("69")
    private int rollNo;
	@Value("Rahul")

    private String name;
	@Value("DS")
    private String branch;
	@Value("C")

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
