package com.allmeen;

import org.springframework.stereotype.Component;

@Component("com1") // in the bracket you can customize the name of the bean of the class othwerwise is will assign the name of class starting with small letter
public class Laptop implements Computer {
    public Laptop(){
        System.out.println("Laptop Object created");
    }

    @Override
    public void compile(){
        System.out.println("Compiling using Laptop");
    }
}
