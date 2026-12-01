package com.school.management;

import org.springframework.boot.SpringApplication;

/**
 * Runs the application locally against a seeded MySQL Testcontainer, with no docker-compose or
 * credentials needed: {@code ./mvnw spring-boot:test-run}.
 */
public class TestSchoolManagementApplication {

	public static void main(String[] args) {
		SpringApplication.from(SchoolManagementApplication::main)
				.with(MySqlTestcontainersConfiguration.class)
				.run(args);
	}
}
