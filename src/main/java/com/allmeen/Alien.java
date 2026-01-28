package com.allmeen;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component // this annotation helps Spring framework to understand that object of this class is to managed by Spring and using this eleminate the need of doing configuration by Java AppConfig or XML config

public class Alien {
    @Autowired
    @Qualifier("com2")
    private Computer com;
    private int age;
    String name;

    public Alien(){    // as Constructor is auto. called when object is created therefore this is to demonstrate that object is created in the ApplicationContext of the main file
        System.out.println("Object created");
    }

//    public Alien(String name, int age, Computer com){
//        System.out.println("Para Constructor called");
//        this.name=name;
//        this.age= age;
//        this.com=com;
//    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        System.out.println();
        this.age = age;  // we can assign this age value from the property in xml code and this concept is called setter injection as you are using setter method to assign the value
    }

    public Computer getCom(){
        return com;
    }

    public void setCom(Computer com){
        System.out.println("Computer setters called");
        this.com=com;
    }

    public void code(){
        System.out.println("Coding");
        com.compile();
    }
}
