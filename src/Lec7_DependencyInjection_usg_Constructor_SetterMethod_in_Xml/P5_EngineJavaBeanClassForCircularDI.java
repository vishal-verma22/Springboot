package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;

// Engine class 
public class P5_EngineJavaBeanClassForCircularDI {

	String engineNo;
	String engineBackup;
	int engineCost;
	P5_CarJavaBeanClassForCircularDI carDetails; // Car class dependency

	public void setEngineNo(String engineNo) {
		this.engineNo = engineNo;
	}

	public void setEngineBackup(String engineBackup) {
		this.engineBackup = engineBackup;
	}

	public void setEngineCost(int engineCost) {
		this.engineCost = engineCost;
	}

	public void setCarDetails(P5_CarJavaBeanClassForCircularDI carDetails) {
		this.carDetails = carDetails;

	}

	public P5_CarJavaBeanClassForCircularDI getCarDetails() {
		System.out.println("Printing Car Details from Engine class");

		return carDetails;
	}


	@Override
	public String toString() {
		return "Engine No:" + engineNo + ", Engine Backup:" + engineBackup + ",Engine Cost:" + engineCost;
	}
}
