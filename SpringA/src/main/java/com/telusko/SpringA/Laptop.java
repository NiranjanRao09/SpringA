package com.telusko.SpringA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Laptop implements Cpu {


    public void Compile(){
       System.out.println("Compiling Using Laptop");

    }
}
