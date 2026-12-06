package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class P3_TeacherJavaBasedConfiguration {
	
	
	@Bean
	public P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createTeacherObj1() {
		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech1 = new P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		tech1.setTeacherid(21);
		tech1.setTeachingSubject("Math");
		tech1.setTeacherName("priya");
		tech1.setTeacherExperience(05);;
		return tech1;

	}
	

	@Bean
	public P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createTeacherObj2() {
		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech2 = new P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		tech2.setTeacherid(29);
		tech2.setTeachingSubject("chemistry");
		tech2.setTeacherName("rohan");
		tech2.setTeacherExperience(9);
		return tech2;
	}
}
