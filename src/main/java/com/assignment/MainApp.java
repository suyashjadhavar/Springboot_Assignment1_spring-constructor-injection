package com.assignment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Load the Spring XML application context
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Retrieve the Soldier bean
        Soldier soldier = context.getBean("soldier", Soldier.class);

        // Perform attack
        soldier.perform();
        
        // Close context to clean up resources
        if (context instanceof org.springframework.context.ConfigurableApplicationContext) {
            ((org.springframework.context.ConfigurableApplicationContext) context).close();
        }
    }
}
