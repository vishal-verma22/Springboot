
package Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext;

/*
 * 
AIM:

Is program mein hum Spring Framework ke BeanFactory IoC Container
aur XML-based configuration ka use karke Student bean ko retrieve
karenge aur uska data display karenge.

here we not access the getter setter method only we acess the display method

====================================================================

THEORY: SPRING IoC CONTAINER

Spring Framework mein IoC (Inversion of Control) ek principle hai,
jisme object creation aur object management ki responsibility
developer ke bajaye Spring IoC Container handle karta hai.

Spring IoC Container ke mainly 2 types hote hain:

1. BeanFactory
2. ApplicationContext

                  SPRING IoC CONTAINER
                          |
                    BeanFactory
                     (Interface)
                          |
              -------------------------
              |                       |
         XmlBeanFactory        ApplicationContext
             (Class)             (Sub-Interface)
               |                       |
          Basic Container        Advanced Container
                                      |
                         -------------------------
                         |                       |
             ClassPathXmlApplicationContext  AnnotationConfigApplicationContext
                       (Class)                    (Class)

1. BeanFactory:

- BeanFactory Spring IoC Container ka basic interface hai.
- Ye beans ko create, configure aur manage karta hai.
- Default implementation mein beans generally getBean() call
  karne par create hote hain.
- Example: XmlBeanFactory.


====================================================================

WORKING (SHORT):

1. Sabse pehle hum Student ki JavaBean/POJO class aur XML
   configuration file create karte hain.

2. JavaBean class mein variables, constructors, getter-setter
   methods aur display() method define karte hain.

3. XML file mein Student class ka bean define karte hain aur
   uski configuration provide karte hain, jaise bean ka class,
   ID aur properties.

4. Main class mein ClassPathResource ka use karke XML
   configuration file ko classpath se load karte hain.

5. XmlBeanFactory ka object create karke usmein XML Resource
   pass karte hain. Isse Spring IoC Container ready hota hai
   aur XML mein defined bean ki information register ho jaati hai.

6. Jab hum getBean() method call karte hain, tab Spring Container
   XML file mein getBean() method ke andar diye gaye bean ID/name
   ko search karta hai.

   Agar bean mil jaata hai, toh Spring uski configuration ke
   according Student class ka object create karta hai.

   XML file ke property tag mein jo bhi values define hoti hain,
   Spring Student class ke corresponding setter methods call
   karke un values ko object ke variables mein set karta hai.

   Finally, getBean() method us created bean ka reference return
   karta hai.

7. Finally, returned Student object ke display() method ko
   call karke student ka data display karte hain.

====================================================================

====================================================================

DETAILED WORKING:

STEP 1: JAVA BEAN CLASS AUR XML FILE CREATE KARNA

1. Sabse pehle hum  ki JavaBean/POJO class(here Student) create karte
   hain.

2. Student class mein hum student ka data store karne ke liye
   variables, constructor, getter-setter methods aur display()
   method define karte hain.

4. Uske baad XML configuration file create karte hain.

5. XML file mein <bean> tag ke through bean(object) define karte hain.
   Ismein class ka fully qualified(with package name+class name) name aur bean ka ID/name
   provide karte hain.

6. Agar object ki properties initialize karni hain, toh
   <property> tag ke through property name aur value provide
   kar sakte hain.


STEP 2: XML RESOURCE LOAD KARNA

Resource resource = new ClassPathResource("XML file path");

1. ClassPathResource Spring Framework ki ek class hai.
   Iska use classpath se XML configuration file ko locate
   aur load karne ke liye hota hai.

2. Resource Spring Framework ka ek interface hai, jo XML file
   jaise resource ko represent karta hai.

3. ClassPathResource ka object Resource interface ke reference
   mein store hota hai.

4. Is step mein XML resource load hota hai. Student object
   create nahi hota.


STEP 3: SPRING IoC CONTAINER CREATE KARNA

BeanFactory container = new XmlBeanFactory(resource);

1. XmlBeanFactory Spring Framework ki ek class hai, jo
   BeanFactory interface ko implement karti hai.

2. new XmlBeanFactory(resource) likhne par XmlBeanFactory
   class ka constructor call hota hai.

3. Constructor mein Resource object pass karte hain, jiske
   through XmlBeanFactory XML configuration file ko read
   aur parse karta hai.

4. XML file mein defined bean ki information ko Bean Definition
   kaha jata hai.

5. Bean Definition mein bean ka ID, Java class ka naam,
   properties, property values aur constructor arguments
   jaise configuration details ho sakte hain.

6. XmlBeanFactory in Bean Definitions ko apne container mein
   register karta hai.

7. BeanFactory interface ka reference container variable
   XmlBeanFactory class ke object ko hold karta hai.

8. Ab Spring IoC Container ready hai, jo registered Bean
   Definitions ke according beans ko create aur manage karega.

NOTE:

Default lazy initialization mein is step par singleton bean
ka actual object generally create nahi hota. Abhi bean ki
configuration information register hoti hai.


STEP 4: getBean() METHOD CALL KARNA

container.getBean("studBean1");

1. getBean() BeanFactory interface ka method hai.

2. Jab hum getBean("studBean1") call karte hain, toh Spring
   Container registered Bean Definitions mein "studBean1"
   naam ka bean search karta hai.

3. Agar bean definition available hai, toh Spring check karta
   hai ki us bean ka object pehle se create hua hai ya nahi.

4. Agar object pehle se create nahi hua hai, toh Spring XML
   mein defined Java class ka object create karta hai.

5. Yahan Student class define hai, isliye Spring Student
   class ka object create karega.


STEP 5: SETTER METHODS CALL HONA

1. Student object create hone ke baad Spring XML configuration
   mein defined properties ko check karta hai.

2. Agar XML mein <property> tag define kiya gaya hai, toh
   Spring us property ke corresponding setter method ko
   Student class mein identify karta hai.

Example XML:

<property name="id" value="101"/>
<property name="name" value="Vishal"/>

3. name="id" hone par Student class ka setId() method call hoga.

   setId(101);

4. name="name" hone par Student class ka setName() method
   call hoga.

   setName("Vishal");

5. Is tarah Spring Student object ke variables mein values
   initialize karta hai.

IMPORTANT:

Setter methods hamari Student JavaBean class ke hote hain.
Spring internally un setter methods ko call karta hai.

Agar XML mein <property> tag define nahi hai, toh setter
method automatically call nahi hoga.


STEP 6: BEAN REFERENCE RETURN KARNA

P1_StudentSpringPrgrmUsgBeanfactoryXmlBasedConfiguration stud1 =
    (P1_StudentSpringPrgrmUsgBeanfactoryXmlBasedConfiguration)
    container.getBean("studBean1");

1. Object create hone aur configured properties initialize
   hone ke baad Spring Container bean ka reference return karta hai.

2. BeanFactory interface ka getBean() method Object return type
   provide karta hai.

3. Iska matlab actual object Object class ka nahi hota.
   Actual object Student class ka hi hota hai.

4. Lekin method ka return type Object hone ki wajah se hume
   Student class mein typecasting karni padti hai.

5. Typecasting ke baad returned reference stud1 variable
   mein store ho jata hai.

6. Ab stud1 ke through Student class ke methods access kar
   sakte hain.


STEP 7: STUDENT DATA DISPLAY KARNA

stud1.display();

1. Ab stud1 reference ke paas Student object ka reference hai.

2. Is reference ka use karke Student class ka display()
   method call karte hain.

3. Finally, Student object ka data display hota hai.


====================================================================

IMPORTANT NOTE:

BeanFactory default singleton beans ke liye lazy initialization
follow karta hai.

Iska matlab BeanFactory XML configuration load karte waqt
generally singleton bean objects pehle se create nahi karta.

Jab user pehli baar getBean() call karta hai, tab required
singleton bean ka object create hota hai.

Agar same singleton bean ko dobara getBean() se retrieve karte
hain, toh generally wahi existing object reference return hota hai.

====================================================================
*/

import org.springframework.beans.factory.BeanFactory;
// BeanFactory Spring IoC Container ka interface hai.

import org.springframework.beans.factory.xml.XmlBeanFactory;

import org.springframework.core.io.ClassPathResource;

import org.springframework.core.io.Resource;


public class P1_StudentSpringPrgmMainApp {

    public static void main(String args[]) {

        // XML configuration file ko classpath se load kar rahe hain.
        Resource resource = new ClassPathResource(
                "Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext/P1_XmlBasedBeanConfigurationResources.xml");


        // Spring IoC Container create kar rahe hain.
        // XmlBeanFactory XML configuration ko read aur parse karega.
        BeanFactory container = new XmlBeanFactory(resource);


        // XML file se studBean1 naam ka Student bean retrieve kar rahe hain.
        // getBean() Object return karta hai, isliye Student class mein
        // typecasting kar rahe hain.
        P1_StudentSpringPrgmUsgBeanfactoryXmlBasedConfiguration stud1 =
                (P1_StudentSpringPrgmUsgBeanfactoryXmlBasedConfiguration)
                container.getBean("studBean1");


        // Student object ka display() method call kar rahe hain.
        stud1.display();

    }

}
