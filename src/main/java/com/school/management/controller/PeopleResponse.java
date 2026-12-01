package com.school.management.controller;

import java.util.List;

import com.school.management.model.Person;

/** JSON envelope for a list of people: {@code {"data": [...]}}. */
public record PeopleResponse(List<? extends Person> data) {
}
