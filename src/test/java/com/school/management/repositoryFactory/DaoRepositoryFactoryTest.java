package com.school.management.repositoryFactory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.repositories.DaoRepository;

class DaoRepositoryFactoryTest {

	@Test
	void registersEachRepositoryUnderItsModelName() {
		DaoRepository students = repository("student");
		DaoRepository teachers = repository("teacher");

		DaoRepositoryFactory factory = new DaoRepositoryFactory(List.of(students, teachers));

		assertThat(factory.getRepository("student")).isSameAs(students);
		assertThat(factory.getRepository("teacher")).isSameAs(teachers);
		assertThat(factory.isValidModelName("student")).isTrue();
	}

	@Test
	void unknownModelIsNotValid() {
		DaoRepositoryFactory factory = new DaoRepositoryFactory(List.of(repository("student")));

		assertThat(factory.isValidModelName("parent")).isFalse();
		assertThat(factory.getRepository("parent")).isNull();
	}

	@Test
	void duplicateModelNamesFailFast() {
		assertThatThrownBy(() -> new DaoRepositoryFactory(List.of(repository("student"), repository("student"))))
				.isInstanceOf(IllegalStateException.class);
	}

	private static DaoRepository repository(String modelName) {
		return new DaoRepository() {
			@Override
			public String modelName() {
				return modelName;
			}

			@Override
			public People<? extends Person> getAll(String searchTerm) {
				return null;
			}
		};
	}
}
