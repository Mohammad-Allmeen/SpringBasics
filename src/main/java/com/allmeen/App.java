package com.allmeen;

import config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        // Code for Java based configuration

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj= context.getBean(Alien.class);
        obj.code();
        obj.setAge(21);
        System.out.println(obj.getAge());

        Desktop dt = context.getBean("com2", Desktop.class);
        dt.compile();

        Desktop dt2 = context.getBean("com2", Desktop.class);
        dt2.compile();




        /*

        // Code when configuration is done using XML

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml"); // this class creates the IOC container that stores the beans, moreover in xml file you need to do configuration of every class
        Alien obj = (Alien) context.getBean("alien"); // this code get the object from the above container created
        obj.code();
        System.out.println(obj.getAge());
        System.out.println(obj.name);


        /*
        obj.age=21; // scope singleton same 21 for both, scope -> prototype different value for both the reference
        System.out.println(obj.age);
        obj.code();

        Alien obj2= (Alien) context.getBean("alien");
        System.out.println(obj2.age);
        obj2.code(); // if the scope is singleton only one object will be created for Alien and same will be used for both the reference but if the scope is prototype it will create different object

       */
    }
}
