package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;
// java based configuration class 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P8_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethdDependencyInjection {

	@Bean("studObj1")
	public P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection creatingStudObj1() {

		P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection stud1 = new P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection();
		stud1.setName("Sanika");
		stud1.setRollNo(68);
		// stud1.setAddress(creatingAddressObj1()); // Manually injecting dependency using setter method.
		return stud1;
	}

	@Bean("addressObj1")

	public P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection creatingAddressObj1() {

		P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection add1 = new P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection();
		add1.setPincode(425764);
		add1.setHouseNo(4235);
		add1.setCity("Thane");

		return add1;
	}

}
