package com.excelr;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {

    public static void main(String[] args) {
        
        // Load configuration class directly, not as a string
        ApplicationContext con = new AnnotationConfigApplicationContext(Config.class);
        
        // Fetch the bean defined by the @Bean method 'myOwnMethod'
        Employee e1 = con.getBean("myOwnMethod", Employee.class);
        
        System.out.println(e1);
        
        System.out.println("how are hithub")
    }
}
