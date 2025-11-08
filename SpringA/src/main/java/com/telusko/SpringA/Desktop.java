package com.telusko.SpringA;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class Desktop implements Cpu {

    public void Compile(){
        System.out.println("Compiling using Desktop");
    }
}
