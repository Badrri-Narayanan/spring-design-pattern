package com.school.management.service;

import java.util.List;

import com.school.management.model.Person;

public interface PeopleService {
	List<? extends Person> findPeople(String personType, String searchTerm);
}
