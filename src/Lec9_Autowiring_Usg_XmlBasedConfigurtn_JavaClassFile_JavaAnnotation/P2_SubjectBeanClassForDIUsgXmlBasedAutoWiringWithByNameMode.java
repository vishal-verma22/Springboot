
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import java.util.List;
import java.util.Map;

// subject bean class

public class P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode {

    private List<String> subjectName;
    private Map<String,Integer> subjectCode;
    private List<String> subjectMarks;

    public void setSubjectName(List<String> subjectName) {
        this.subjectName = subjectName;
    }

    public void setSubjectCode( Map<String,Integer>  subjectCode) {
        this.subjectCode = subjectCode;
    }

    public void setSubjectMarks(List<String> subjectMarks) {
        this.subjectMarks = subjectMarks;
    }

    public List<String> getSubjectName() {
        return subjectName;
    }

    public  Map<String,Integer>  getSubjectCode() {
        return subjectCode;
    }

    public List<String> getSubjectMarks() {
        return subjectMarks;
    }

    
    @Override
    public String toString() {
        return "[subjectName=" + subjectName
                + ", subjectCode=" + subjectCode
                + ", subjectMarks=" + subjectMarks + "]";
    }
    
    public void display() {
        System.out.println("Subject Name  : " + subjectName);
        System.out.println("Subject Code  : " + subjectCode);
        System.out.println("Subject Marks : " + subjectMarks);
    }
}
