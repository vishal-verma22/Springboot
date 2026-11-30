package Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext;

public class P2_StudentSpringPrgmUsgApplicationContextXmlBasedConfiguration {

	private int id;
	private String name;
	private String branch;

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


	public void display() {

		System.out.println("id:" + id);
		System.out.println("name:" + name);
		System.out.println("branch:" + branch);		
	}

}
