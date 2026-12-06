package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P3_StudentJavaBasedConfiguration {

	@Bean
	public P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createStudObj1() {
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std1 = new P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		std1.setStudentAge(21);
		std1.setStudentBranch("computer Engg");
		std1.setStudentCollege("Scoe");
		std1.setStudentId(01);
		std1.setStudentName("vishal");
		return std1;

	}
	

	@Bean
	public P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createStudObj2() {
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std2 = new P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		std2.setStudentAge(19);
		std2.setStudentBranch("Aiml Engg");
		std2.setStudentCollege("pillai");
		std2.setStudentId(02);
		std2.setStudentName("ashwin");
		return std2;

	}

}
