package com.airline;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AirlineApplication {
	
	Logger logger = LoggerFactory.getLogger(AirlineApplication.class);
	
	public void init() {
		logger.info("Applcaition started");
	}

	public static void main(String[] args) {
		SpringApplication.run(AirlineApplication.class, args);
	}

}
