package com.school.management.repository.factory;

import com.school.management.repository.PeopleRepository;

public interface PeopleRepositoryFactory {
	PeopleRepository getRepository(String modelName);
	boolean isValidModelName(String modelName);
}
