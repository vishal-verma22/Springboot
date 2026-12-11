package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
// Engine class 
public class P3_EngineJavaBeanClassForDI {

	String engineNo;
	String engineBackup;
	int engineCost;

	P3_EngineJavaBeanClassForDI(String engineNo, String engineBackup, int engineCost) {

		this.engineBackup = engineBackup;
		this.engineCost = engineCost;
		this.engineNo = engineNo;
	}
	public void setEngineNo(String engineNo) {
		this.engineNo = engineNo;
	}

	public void setEngineBackup(String engineBackup) {
		this.engineBackup = engineBackup;
	}

	public void setEngineCost(int engineCost) {
		this.engineCost = engineCost;
	}

	@Override
	public String toString() {
		return "Engine No:"+engineNo+", Engine Backup:"+engineBackup +",Engine Cost:"+engineCost ;
	}
}
