package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P7_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatn {
	
	
	@Bean("studObj1")
	public P1_StudentBeanClassForXmlBasedManualDI creatingStudObj1() {
		
		P1_StudentBeanClassForXmlBasedManualDI stud1=new P1_StudentBeanClassForXmlBasedManualDI();
		stud1.setName("Rahul");
		stud1.setRollNo(66);
		stud1.setAddress(creatingAddressObj1()); // Manually injecting dependency using setter method.		
		return stud1;
	}
	
	
	@Bean("addressObj1")

	public P1_AddressBeanClassForXmlBasedManualDI creatingAddressObj1() {
		
		P1_AddressBeanClassForXmlBasedManualDI add1=new P1_AddressBeanClassForXmlBasedManualDI();
		add1.setPincode(458756);
		add1.setHouseNo(654);
		add1.setCity("jharkhi");

	return add1;
	}
	

}
