package com.p12.beans;

// student bean and bean creation using component annontaion


@
public class P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn {

	String name;
	int rollno;
	String div;
	String branch;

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

		System.out.println("Name   : " + name);
		System.out.println("Roll No: " + rollno);
		System.out.println("Div    : " + div);
		System.out.println("Branch : " + branch);

	}

}
