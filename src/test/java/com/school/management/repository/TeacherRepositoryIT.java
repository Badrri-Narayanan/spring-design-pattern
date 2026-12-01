package com.school.management.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;

import com.school.management.MySqlTestcontainersConfiguration;
import com.school.management.model.Teacher;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({ MySqlTestcontainersConfiguration.class, TeacherRepository.class })
class TeacherRepositoryIT {

	@Autowired
	TeacherRepository repository;

	@Test
	void withoutSearchTermReturnsEverySeededTeacher() {
		assertThat(repository.findByName("  ")).hasSize(15);
	}

	@Test
	void mapsEveryColumnOfAMatchingTeacher() {
		assertThat(repository.findByName("Susie"))
				.containsExactly(new Teacher("Susie Underwood", "Physics", "wuduje@ikunar.na", 6, 1));
	}

	@Test
	void returnsAllTeachersWhoseNameContainsTheTerm() {
		assertThat(repository.findByName("underwood")).extracting(Teacher::getName)
				.containsExactlyInAnyOrder("Susie Underwood", "Alta Underwood");
	}

	@Test
	void returnsEmptyListWhenNothingMatches() {
		assertThat(repository.findByName("Nobody")).isEmpty();
	}
}
