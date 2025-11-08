package com.telusko.SpringA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {


    Cpu obj;

    public Cpu getObj() {
        return obj;
    }

    @Autowired
    @Qualifier("desktop")
    public void setObj(Cpu obj) {
        this.obj = obj;
    }

    public void coding(){
        obj.Compile();
    }
}
