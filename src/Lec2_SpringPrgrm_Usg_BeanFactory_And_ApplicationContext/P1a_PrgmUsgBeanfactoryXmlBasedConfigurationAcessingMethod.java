package Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext;

public class P1a_PrgmUsgBeanfactoryXmlBasedConfigurationAcessingMethod {

	
	int id;
	String name;
	String branch;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	

	
	void display() {
		
		System.out.println("id:"+id);
		System.out.println("name:"+name);
		System.out.println("branch:"+branch);
	}
	
	
}
