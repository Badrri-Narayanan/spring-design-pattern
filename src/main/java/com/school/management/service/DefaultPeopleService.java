package com.school.management.service;

import org.springframework.stereotype.Service;

import com.school.management.exception.UnknownPersonTypeException;
import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.repository.factory.PeopleRepositoryFactory;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DefaultPeopleService implements PeopleService {

	private final PeopleRepositoryFactory repositoryFactory;

	@Override
	public People<? extends Person> getAllEntities(String personType, String searchTerm) {
		requireSupported(personType);
		return repositoryFactory.getRepository(personType).getAll(searchTerm);
	}

	private void requireSupported(String personType) {
		if (!repositoryFactory.supports(personType)) {
			throw new UnknownPersonTypeException("Unknown person type: " + personType);
		}
	}

}
