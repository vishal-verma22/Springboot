package com.p12.main.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.p12.main.beans.P6_AddressBeanClass;
import com.p12.main.beans.P6_StudentBeanClass;

@Configuration
public class P6_SpringConfigurationFile {

    //===============================================
    // ADDRESS BEAN CREATION
    //===============================================

    @Bean
    public P6_AddressBeanClass createAddressBean() {

        P6_AddressBeanClass address = new P6_AddressBeanClass();

        address.setCity("Mumbai");
        address.setState("Maharashtra");
        address.setCountry("India");
        address.setPincode(400701);

        return address;
    }

    //===============================================
    // STUDENT BEAN CREATION
    //===============================================

    @Bean
    public P6_StudentBeanClass createStudentBean() {

        P6_StudentBeanClass student = new P6_StudentBeanClass();

        student.setRollNo(69);
        student.setName("Rahul");
        student.setBranch("CSE");
        student.setDiv("A");

        // Manual Dependency Injection
        P6_AddressBeanClass address = new P6_AddressBeanClass();

        address.setCity("Mumbai");
        address.setState("Maharashtra");
        address.setCountry("India");
        address.setPincode(400701);

        student.setAddress(address);

        return student;
    }
}