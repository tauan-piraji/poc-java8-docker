package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class postgresJavaAngularApplication {

  public static void main(String[] args) {
    SpringApplication.run(postgresJavaAngularApplication.class, args);
  }

  @Value("${server.port}")
  private int serverPort;
  @Value("${server.servlet.context-path}")
  private String contextPath;
  @Value("${springdoc.swagger-ui.path}")
  private String swaggerPath;

  @Bean
  public CommandLineRunner commandLineRunner() {
    return args -> {
      String hostAddress = java.net.InetAddress.getLocalHost().getHostAddress();
      System.out.println("####################################################");
      System.out.println("Swagger UI: http://" + hostAddress + ":" + serverPort + contextPath + swaggerPath);
      System.out.println("####################################################");
    };
  }
}