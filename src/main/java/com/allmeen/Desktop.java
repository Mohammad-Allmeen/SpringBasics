package com.allmeen;

import org.springframework.stereotype.Component;

@Component("com2")
public class Desktop implements Computer{

    public Desktop(){
        System.out.println("Desktop Object Created");
    }
    @Override
    public void compile(){
        System.out.println("Compiling using Desktop");
    }
}
