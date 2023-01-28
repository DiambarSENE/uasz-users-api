package sn.uasz.api.users;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@RestController
@SpringBootApplication()
public class UserApiApplication {

	public static void main(String[] args) {

		SpringApplication.run(UserApiApplication.class, args);
	}



}
//@SpringBootApplication(exclude = SecurityAutoConfiguration.class)