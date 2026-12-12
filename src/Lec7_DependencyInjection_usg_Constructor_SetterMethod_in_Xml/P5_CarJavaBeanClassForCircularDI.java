package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;

// car class 
public class P5_CarJavaBeanClassForCircularDI {
	
	String carName;
	int modelNo;
	String color;
	P5_EngineJavaBeanClassForCircularDI engine;   //Engine class dependency 

	
	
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
	public P5_EngineJavaBeanClassForCircularDI getEngine() {
		System.out.println("Printing Engine Details from car class");

		return engine;
	}
	public void setEngine(P5_EngineJavaBeanClassForCircularDI engine) {
		this.engine = engine;
	}
	
	

	void display() {
		
		System.out.println("Car Name:"+carName);
		System.out.println("Car Color:"+color);
		System.out.println("Car ModelNo:"+modelNo);
		System.out.println("Car Engine:"+engine);

		
	}
	
	@Override
	public String toString() {
		return "Car Name:" + carName + ", Car Model No:" + modelNo + ",Car Color:" + color;
	}
	

}
