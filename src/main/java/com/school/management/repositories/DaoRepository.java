package com.school.management.repositories;

import com.school.management.model.People;
import com.school.management.model.Person;

public interface DaoRepository {

	/** Path segment this repository is served under, e.g. {@code student}. */
	String modelName();

	People<? extends Person> getAll(String searchTerm);

}