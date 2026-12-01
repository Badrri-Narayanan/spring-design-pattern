package com.school.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
	public PeopleResponse getPeople(@PathVariable String personType,
			@RequestParam(required = false) String searchTerm) {
		return new PeopleResponse(peopleService.findPeople(personType, searchTerm));
	}
}
