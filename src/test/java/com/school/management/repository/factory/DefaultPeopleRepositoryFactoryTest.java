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
	void registersEachRepositoryUnderItsPersonType() {
		PeopleRepository students = repository("student");
		PeopleRepository teachers = repository("teacher");

		DefaultPeopleRepositoryFactory factory = new DefaultPeopleRepositoryFactory(List.of(students, teachers));

		assertThat(factory.getRepository("student")).isSameAs(students);
		assertThat(factory.getRepository("teacher")).isSameAs(teachers);
		assertThat(factory.supports("student")).isTrue();
	}

	@Test
	void unknownModelIsNotValid() {
		DefaultPeopleRepositoryFactory factory = new DefaultPeopleRepositoryFactory(List.of(repository("student")));

		assertThat(factory.supports("parent")).isFalse();
		assertThat(factory.getRepository("parent")).isNull();
	}

	@Test
	void duplicatePersonTypesFailFast() {
		assertThatThrownBy(() -> new DefaultPeopleRepositoryFactory(List.of(repository("student"), repository("student"))))
				.isInstanceOf(IllegalStateException.class);
	}

	private static PeopleRepository repository(String personType) {
		return new PeopleRepository() {
			@Override
			public String personType() {
				return personType;
			}

			@Override
			public People<? extends Person> findByName(String searchTerm) {
				return null;
			}
		};
	}
}
