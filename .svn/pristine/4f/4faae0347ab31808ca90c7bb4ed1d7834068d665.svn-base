package com.credentek.fantailpm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableAsync;
@EnableAsync
@SpringBootApplication
@EnableAutoConfiguration
//@CrossOrigin("*")
//@ComponentScan("com.credentek.fantailpm.*")
@PropertySource("classpath:commonmessages.properties")
public class FileTransferApplication {

	
	private static final Logger logger=LoggerFactory.getLogger(FileTransferApplication.class);

	
	public static void main(String[] args) {
		SpringApplication.run(FileTransferApplication.class, args);
		logger.info("*********************************");
		logger.info("Fantail Service Started Successfully");
		logger.info("*********************************");
	}

}