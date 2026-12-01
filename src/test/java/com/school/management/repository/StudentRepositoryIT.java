package com.school.management.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;

import com.school.management.MySqlTestcontainersConfiguration;
import com.school.management.model.Student;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({ MySqlTestcontainersConfiguration.class, StudentRepository.class })
class StudentRepositoryIT {

	@Autowired
	StudentRepository repository;

	@Test
	void withoutSearchTermReturnsEverySeededStudent() {
		assertThat(repository.findByName(null)).hasSize(15);
	}

	@Test
	void mapsEveryColumnOfAMatchingStudent() {
		assertThat(repository.findByName("viola"))
				.containsExactly(new Student(1, "Viola Byrd", LocalDate.of(1998, 2, 22), "dibno@kurinse.bt", "Class 8"));
	}

	@Test
	void matchesAnywhereInTheNameIgnoringCase() {
		assertThat(repository.findByName("LAMBERT")).extracting(Student::getName).containsExactly("Frederick Lambert");
	}

	@Test
	void treatsLikeWildcardsLiterally() {
		assertThat(repository.findByName("%")).isEmpty();
		assertThat(repository.findByName("_")).isEmpty();
	}
}
