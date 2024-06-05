package com.esg.esgProject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.esg.esgProject")
public class EsgProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(EsgProjectApplication.class, args);
	}

}
