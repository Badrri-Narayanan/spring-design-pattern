package com.school.management.repository;

import com.school.management.model.People;
import com.school.management.model.Person;

public interface PeopleRepository {

	/** Path segment this repository is served under, e.g. {@code student}. */
	String personType();

	People<? extends Person> findByName(String searchTerm);

}