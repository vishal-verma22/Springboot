package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;
// java based configuration class 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P7_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection {

	@Bean("studObj1")
	public P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection creatingStudObj1() {

		P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection stud1 = new P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection();
		stud1.setName("sachin");
		stud1.setRollNo(68);
		// stud1.setAddress(creatingAddressObj1()); // Manually injecting dependency using setter method.
		return stud1;
	}

	@Bean("addressObj1")

	public P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection creatingAddressObj1() {

		P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection add1 = new P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection();
		add1.setPincode(33564);
		add1.setHouseNo(423);
		add1.setCity("saranda");

		return add1;
	}

}
