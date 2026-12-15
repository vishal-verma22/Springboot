package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//Address bean class

@Component("addObj")
public class P11_AddressBeanClassForAutoWiringUsgComponentScanWithField {
	@Value("231")
	private int houseNo;

	@Value("KoperKhairne")

	private String city;
	@Value("40010")

	private int pincode;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public int getHouseNo() {
		return houseNo;
	}

	public void setHouseNo(int houseNo) {
		this.houseNo = houseNo;
	}

	public void display() {
		System.out.println("Student Address details");
		System.out.println("House No:" + houseNo);
		System.out.println("City :" + city);
		System.out.println("Pincode :" + pincode);
	}

	@Override
	public String toString() {
		return "House no:" + houseNo + " City:" + city + " Pincode:" + pincode;
	}
}
