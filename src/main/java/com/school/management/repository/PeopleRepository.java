package com.school.management.repository;

import java.util.List;

import com.school.management.model.Person;

public interface PeopleRepository {

	/** Path segment this repository is served under, e.g. {@code student}. */
	String personType();

	List<? extends Person> findByName(String searchTerm);

}