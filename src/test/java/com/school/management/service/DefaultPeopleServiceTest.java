package com.school.management.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.school.management.exception.InvalidPeopleException;
import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.model.student.Student;
import com.school.management.model.student.Students;
import com.school.management.repository.PeopleRepository;
import com.school.management.repository.factory.PeopleRepositoryFactory;

@ExtendWith(MockitoExtension.class)
class DefaultPeopleServiceTest {

	@Mock
	PeopleRepositoryFactory repositoryFactory;

	@Mock
	PeopleRepository studentRepository;

	@InjectMocks
	DefaultPeopleService peopleService;

	@Test
	void returnsPeopleFromTheRepositoryForTheModel() {
		Students students = new Students(List.of(new Student()));
		when(repositoryFactory.isValidModelName("student")).thenReturn(true);
		when(repositoryFactory.getRepository("student")).thenReturn(studentRepository);
		when(studentRepository.getAll("ann")).thenAnswer(invocation -> students);

		People<? extends Person> result = peopleService.getAllEntities("student", "ann");

		assertThat(result).isSameAs(students);
	}

	@Test
	void rejectsUnknownModelWithoutTouchingRepositories() {
		when(repositoryFactory.isValidModelName("parent")).thenReturn(false);

		assertThatThrownBy(() -> peopleService.getAllEntities("parent", null))
				.isInstanceOf(InvalidPeopleException.class)
				.hasMessage("Unknown model: parent");
		verify(repositoryFactory, never()).getRepository("parent");
	}
}
