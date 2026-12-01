package com.school.management;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Import;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/** Runs the whole application over HTTP against a real, seeded MySQL container. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(MySqlTestcontainersConfiguration.class)
class SchoolManagementApplicationIT {

	private static final ParameterizedTypeReference<Map<String, List<Map<String, Object>>>> PEOPLE =
			new ParameterizedTypeReference<>() {
			};

	@Autowired
	TestRestTemplate restTemplate;

	@Test
	void healthCheckReportsServerOnline() {
		assertThat(restTemplate.getForObject("/api", String.class)).isEqualTo("server online");
	}

	@Test
	void listsEveryStudent() {
		assertThat(getPeople("/api/student/all").getBody().get("data")).hasSize(15);
	}

	@Test
	void filtersTeachersBySearchTerm() {
		ResponseEntity<Map<String, List<Map<String, Object>>>> response =
				getPeople("/api/teacher/all?searchTerm=underwood");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(response.getBody().get("data"))
				.extracting(teacher -> teacher.get("name"))
				.containsExactlyInAnyOrder("Susie Underwood", "Alta Underwood");
	}

	@Test
	void serialisesStudentFieldsAsSnakeCaseWithIsoDates() {
		Map<String, Object> viola = getPeople("/api/student/all?searchTerm=Viola").getBody().get("data").get(0);

		assertThat(viola).containsEntry("name", "Viola Byrd")
				.containsEntry("roll_number", 1)
				.containsEntry("date_of_birth", "1998-02-22")
				.containsEntry("current_grade", "Class 8");
	}

	@Test
	void unknownPersonTypeReturns404() {
		ResponseEntity<Map<String, Object>> response = restTemplate.exchange("/api/parent/all", HttpMethod.GET, null,
				new ParameterizedTypeReference<Map<String, Object>>() {
				});

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
		assertThat(response.getBody()).containsEntry("message", "Unknown person type: parent");
	}

	private ResponseEntity<Map<String, List<Map<String, Object>>>> getPeople(String url) {
		return restTemplate.exchange(url, HttpMethod.GET, null, PEOPLE);
	}
}
