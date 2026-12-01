package com.school.management.repository.factory;

import com.school.management.repository.PeopleRepository;

public interface PeopleRepositoryFactory {
	PeopleRepository getRepository(String personType);
	boolean supports(String personType);
}
