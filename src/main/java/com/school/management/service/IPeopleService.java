package com.school.management.service;

import com.school.management.model.interfaces.People;

public interface IPeopleService {
	People getAllEntities(String modelName, String searchTerm);
}
