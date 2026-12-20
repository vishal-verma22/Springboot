package com.p12.main.resource;
//  Configuration file 

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//Configuration class

import com.p12.main.beans.P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn;

@Configuration

public class P2_SpringConfigurationFile {

    @Bean("studObj1")
    public P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn creatingStudObj1() {

        P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn stud =
                new P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn();

        stud.setBranch("It");
        stud.setDiv("B");
        stud.setName("sanika jadhav");
        stud.setRollno(67);

        return stud;
    }
}