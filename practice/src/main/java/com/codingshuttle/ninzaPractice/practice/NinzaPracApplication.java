package com.codingshuttle.ninzaPractice.practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NinzaPracApplication implements CommandLineRunner {
	@Autowired
	DB db;
	public static void main(String[] args) {
		SpringApplication.run(NinzaPracApplication.class, args);
		
	}
	@Override
	public void run(String... args) throws Exception {
		// db = new ProdDB();
		System.out.println(db.getData());
		// TODO Auto-generated method stub
		// throw new UnsupportedOperationException("Unimplemented method 'run'");
	}

}
