package com.school.management.repositoryFactory;

import com.school.management.repository.PeopleRepository;

public interface AbstractDaoRepositoryFactory {
	PeopleRepository getRepository(String modelName);
	boolean isValidModelName(String modelName);
}
