package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

//Address bean class

public class  P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode {
	
	private int houseNo;
	private  String city;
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
		
		this.houseNo=houseNo;
	}
	
	public void display() {
		
		System.out.println("Student  Address details");

		System.out.println("House No:"+houseNo);
		System.out.println("City :"+city);
		System.out.println("Pincode :"+pincode);

		
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "House no:"+houseNo+" City:"+city+" Pincode:"+pincode;
	}

}
