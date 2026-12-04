package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

public class P4_DemonstingThePrgrmOfGivingSameNameToDifferentBeansInXmlBasedConfigurationAndApplicationContextInXmlBasedConfigurationAndApplicationContext {

	String empName;
	int empId;
	String salary;
	String companyName;

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public String getCompanyName() {
		return companyName;
	}

	
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public void display() {

		System.out.println("Id:" + empId);

		System.out.println("Name:" + empName);
		System.out.println("company:" + companyName);
		System.out.println("Salary:" + salary);

	}
}
