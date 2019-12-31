package com.faceprep.spring;

import java.util.ArrayList;
import java.util.Collections;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application{
	public static void main(String args[])
	{
		SpringApplication app = new SpringApplication(Application.class);
		SpringApplication.run(Application.class, args);
	}
}