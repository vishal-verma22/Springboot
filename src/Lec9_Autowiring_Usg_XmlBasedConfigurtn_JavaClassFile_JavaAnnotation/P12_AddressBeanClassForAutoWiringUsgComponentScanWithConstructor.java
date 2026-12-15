package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//Address bean class

@Component("addressObj")
public class P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor {
	private int houseNo;

	private String city;

	private int pincode;

	P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor(@Value("231") int houseNo,
			@Value("KoperKhairne") String city, @Value("40010") int pincode) {

		this.houseNo = houseNo;
		this.city = city;
		this.pincode = pincode;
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
