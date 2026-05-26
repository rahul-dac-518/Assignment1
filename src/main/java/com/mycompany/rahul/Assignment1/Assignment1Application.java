package com.mycompany.rahul.Assignment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Assignment1Application implements CommandLineRunner {

	@Autowired
	CakeBaker cake;

	public static void main(String[] args) {

		SpringApplication.run(Assignment1Application.class, args);
		System.out.println("Starting with assignment 1");
	}

	@Override
	public void run(String... args) throws Exception {
		cake.bakeCake();
	}
}
