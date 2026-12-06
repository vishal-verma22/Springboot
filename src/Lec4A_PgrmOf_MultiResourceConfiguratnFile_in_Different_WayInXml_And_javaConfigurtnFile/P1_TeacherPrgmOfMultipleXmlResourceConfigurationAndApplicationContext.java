package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

public class P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext {
	int teacherid;
	int teacherExperience;

	String teacherName;
	String teachingSubject;

	public int getTeacherid() {
		return teacherid;
	}

	public void setTeacherid(int teacherid) {
		this.teacherid = teacherid;
	}

	public int getTeacherExperience() {
		return teacherExperience;
	}

	public void setTeacherExperience(int teacherExperience) {
		this.teacherExperience = teacherExperience;
	}

	public String getTeacherName() {
		return teacherName;
	}

	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}

	public String getTeachingSubject() {
		return teachingSubject;
	}

	public void setTeachingSubject(String teachingSubject) {
		this.teachingSubject = teachingSubject;
	}

	public void display() {

		System.out.println("Teacher Details");
		System.out.println("Name:" + teacherName);
		System.out.println("Id:" + teacherid);
		System.out.println("Experience:" + teacherExperience);

		System.out.println("Subject:" + teachingSubject);

	}

}
