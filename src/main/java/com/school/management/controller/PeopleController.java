package com.school.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.service.IPeopleService;

@RestController
@RequestMapping("/api")
public class PeopleController {
	
	private final IPeopleService peopleService;

	public PeopleController(IPeopleService peopleService) {
		this.peopleService = peopleService;
	}
	
	@GetMapping
	public String test() {
		return "server online";
	}
	
	@GetMapping("/{people}/all")
	public People<? extends Person> getPeople(@PathVariable String people,
			@RequestParam(required = false) String searchTerm) {
		return peopleService.getAllEntities(people, searchTerm);
	}
}
