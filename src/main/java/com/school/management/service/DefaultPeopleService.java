package com.school.management.service;

import org.springframework.stereotype.Service;

import com.school.management.exception.InvalidPeopleException;
import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.repository.factory.PeopleRepositoryFactory;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DefaultPeopleService implements PeopleService {

	private final PeopleRepositoryFactory repositoryFactory;

	@Override
	public People<? extends Person> getAllEntities(String modelName, String searchTerm) {
		// validate modelName
		validate(modelName);
		
		return repositoryFactory.getRepository(modelName).getAll(searchTerm);
	}

	private void validate(String modelName) {
		if(!repositoryFactory.isValidModelName(modelName)) {
			throw new InvalidPeopleException("Unknown model: " + modelName);
		}
	}

}
