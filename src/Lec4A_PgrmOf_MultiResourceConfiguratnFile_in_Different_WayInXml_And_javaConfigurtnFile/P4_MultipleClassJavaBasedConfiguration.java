package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class P4_MultipleClassJavaBasedConfiguration {
	
   // Student object-1
	@Bean
	public P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createStudObj1() {
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std1 = new P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		std1.setStudentAge(20);
		std1.setStudentBranch("ds Engg");
		std1.setStudentCollege("Ac patil");
		std1.setStudentId(01);
		std1.setStudentName("vikash");
		return std1;

	}
	
	   // Student object-2

	@Bean
	public P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createStudObj2() {
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std2 = new P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		std2.setStudentAge(35);
		std2.setStudentBranch("Iot Engg");
		std2.setStudentCollege("vit");
		std2.setStudentId(02);
		std2.setStudentName("satvik");
		return std2;

	}

	   // Teacher object-1

	@Bean
	public P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createTeacherObj1() {
		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech1 = new P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		tech1.setTeacherid(26);
		tech1.setTeachingSubject("Account And Finance");
		tech1.setTeacherName("manisha");
		tech1.setTeacherExperience(05);;
		return tech1;

	}
	
	   // Teacher object-2

	@Bean
	public P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext createTeacherObj2() {
		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech2 = new P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext();
		tech2.setTeacherid(30);
		tech2.setTeachingSubject("biology");
		tech2.setTeacherName("susma");
		tech2.setTeacherExperience(12);
		return tech2;
	}
	


}
