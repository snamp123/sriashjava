package org.example.spring.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "org.example.spring.apigateway")
public class SpringApigatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringApigatewayApplication.class, args);
		System.out.println("====  Spring Api GateWay application star running =====");
	}
}
