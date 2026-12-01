package com.school.management.repository.factory;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.repository.PeopleRepository;

class DefaultPeopleRepositoryFactoryTest {

	@Test
	void registersEachRepositoryUnderItsModelName() {
		PeopleRepository students = repository("student");
		PeopleRepository teachers = repository("teacher");

		DefaultPeopleRepositoryFactory factory = new DefaultPeopleRepositoryFactory(List.of(students, teachers));

		assertThat(factory.getRepository("student")).isSameAs(students);
		assertThat(factory.getRepository("teacher")).isSameAs(teachers);
		assertThat(factory.isValidModelName("student")).isTrue();
	}

	@Test
	void unknownModelIsNotValid() {
		DefaultPeopleRepositoryFactory factory = new DefaultPeopleRepositoryFactory(List.of(repository("student")));

		assertThat(factory.isValidModelName("parent")).isFalse();
		assertThat(factory.getRepository("parent")).isNull();
	}

	@Test
	void duplicateModelNamesFailFast() {
		assertThatThrownBy(() -> new DefaultPeopleRepositoryFactory(List.of(repository("student"), repository("student"))))
				.isInstanceOf(IllegalStateException.class);
	}

	private static PeopleRepository repository(String modelName) {
		return new PeopleRepository() {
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
