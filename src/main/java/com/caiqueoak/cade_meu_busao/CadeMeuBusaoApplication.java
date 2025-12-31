package com.caiqueoak.cade_meu_busao;

import com.caiqueoak.cade_meu_busao.config.SPTransConfig;
import com.caiqueoak.cade_meu_busao.controllers.BusController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@EnableConfigurationProperties(SPTransConfig.class)
@SpringBootApplication
public class CadeMeuBusaoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CadeMeuBusaoApplication.class, args);
	}

	@Bean
	CommandLineRunner runner(BusController service) {
		return args -> service.test();
	}
}
