
package Lec1_NormalJavaProjectWithoutSpringBoot;


/*
============================================================

PS (Problem Statement):

In a normal Java application without using the Spring
Framework, the developer is responsible for creating
and managing objects manually.

In the Spring Framework, objects are created and managed
by the Spring IoC Container.

The 'new' keyword is used to create objects, and the
constructor is used to initialize their data.

If multiple objects are required in a normal Java
application, the developer has to create each object
manually.

============================================================
*/
class Student {

	int id;
	String name;
	String branch;

	

	public Student(int id, String name, String branch) {

		this.id = id;
		this.name = name;
		this.branch = branch;
	}


	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getBranch() {
		return branch;
	}
}

public class P1_ManualObjectCreation {

	public static void main(String[] args) {

		// ==========================================
		// Manually Creating Student Objects
		// ==========================================

		Student studObj1 = new Student(1, "Vishal", "Computer");

		Student studObj2 = new Student(2, "Rohan", "IT");

		// ==========================================
		// Accessing Object Data Using Getters
		// ==========================================

		System.out.println("Student 1 Details:");
		System.out.println("ID: " + studObj1.getId());
		System.out.println("Name: " + studObj1.getName());
		System.out.println("Branch: " + studObj1.getBranch());

		System.out.println();

		System.out.println("Student 2 Details:");
		System.out.println("ID: " + studObj2.getId());
		System.out.println("Name: " + studObj2.getName());
		System.out.println("Branch: " + studObj2.getBranch());

	}
}
