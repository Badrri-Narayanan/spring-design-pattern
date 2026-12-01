package com.school.management.repositories;

import com.school.management.model.interfaces.People;

public interface DaoRepository {

	/** Path segment this repository is served under, e.g. {@code student}. */
	String modelName();

	People getAll(String searchTerm);

}