package com.school.management;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

/**
 * Starts a MySQL 8 container seeded with the same {@code DB_info/seedData.sql} that docker-compose
 * uses, and points the application's DataSource at it through {@link ServiceConnection}.
 */
@TestConfiguration(proxyBeanMethods = false)
public class MySqlTestcontainersConfiguration {

	@Bean
	@ServiceConnection
	MySQLContainer<?> mysqlContainer() {
		return new MySQLContainer<>(DockerImageName.parse("mysql:8"))
				.withCopyFileToContainer(MountableFile.forHostPath("DB_info/seedData.sql"),
						"/docker-entrypoint-initdb.d/seedData.sql");
	}
}
