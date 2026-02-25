package com.talentrox;

import org.springframework.boot.SpringApplication;
import com.talentrox.config.AdminConfig;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AdminConfig.class)
public class TalentRoxApplication {

	public static void main(String[] args) {
		SpringApplication.run(TalentRoxApplication.class, args);
	}

}
