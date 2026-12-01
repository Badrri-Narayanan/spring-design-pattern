package com.school.management.service;

import com.school.management.model.People;
import com.school.management.model.Person;

public interface PeopleService {
	People<? extends Person> getAllEntities(String personType, String searchTerm);
}
