package com.Inheritence;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InheritenceApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(InheritenceApplication.class, args);
	}

	public void run(String...args){
		Dog mydog = new Dog();
		mydog.display();
	}

}
