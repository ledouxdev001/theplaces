package com.hogo.places.srvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan("com.hogo.places.srvc.core")
@EnableJpaRepositories("com.hogo.places.srvc.persistence.jpa")
@SpringBootApplication
public class SrvcEditorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SrvcEditorApplication.class, args);
	}

}
