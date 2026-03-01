package com.iep.demo.iep;

import com.iep.demo.iep.controller.EventController;
import com.iep.demo.iep.controller.IdeaController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class IepApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(IepApplication.class, args);
	}

}
