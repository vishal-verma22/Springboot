package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;

// car class 
public class P4_CarJavaBeanClassForDI {
	
	String carName;
	int modelNo;
	String color;
	P4_EngineJavaBeanClassForDI engine; 
	
	
	// Dependency: Car class ko apna kaam perform karne ke liye
	// Engine object ki requirement hoti hai, isliye Engine is called a Dependency.
	// So we can say that, Car class is dependent on the Engine class.
	
	P4_CarJavaBeanClassForDI(String carName,int modelNo,String color,P4_EngineJavaBeanClassForDI engine){
		
		
		this.carName=carName;
		this.color=color;
		this.modelNo=modelNo;
		this.engine =engine;
	}
	
	public String getCarName() {
		return carName;
	}
	public void setCarName(String carName) {
		this.carName = carName;
	}
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public P4_EngineJavaBeanClassForDI getEngine() {
		return engine;
	}
	public void setEngine(P4_EngineJavaBeanClassForDI engine) {
		this.engine = engine;
	}
	
	void display() {
		
		System.out.println("Car Name:"+carName);
		System.out.println("Car Color:"+color);
		System.out.println("Car ModelNo:"+modelNo);
		System.out.println("Car Engine:"+engine);

		
	}
	

}
