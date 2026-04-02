package com.klu.Skill4Project;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        // XML Configuration
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student s1 = (Student) context.getBean("student");

        System.out.println("----XML Injection----");
        s1.display();


        // Annotation Configuration
        AnnotationConfigApplicationContext context2 =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        Student s2 = context2.getBean(Student.class);

        System.out.println("----Annotation Injection----");
        s2.display();
    }
}