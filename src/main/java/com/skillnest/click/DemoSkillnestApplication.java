package com.skillnest.click;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoSkillnestApplication {

	public static void main(String[] args) { 
		SpringApplication.run(DemoSkillnestApplication.class, args);
	}

}
