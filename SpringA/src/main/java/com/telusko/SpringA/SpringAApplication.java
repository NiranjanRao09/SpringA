package com.telusko.SpringA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringAApplication.class, args);

		Alien obj=context.getBean(Alien.class);
		obj.coding();



	}

}
