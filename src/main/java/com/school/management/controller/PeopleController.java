package com.school.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.service.PeopleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PeopleController {
	private final PeopleService peopleService;

	@GetMapping
	public String healthCheck() {
		return "server online";
	}
	
	@GetMapping("/{personType}/all")
	public People<? extends Person> getPeople(@PathVariable String personType,
			@RequestParam(required = false) String searchTerm) {
		return peopleService.findPeople(personType, searchTerm);
	}
}
