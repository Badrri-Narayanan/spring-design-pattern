package com.school.management.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public abstract class People<T extends Person> {
	@JsonProperty("data")
	private List<T> people = new ArrayList<>();

	protected People() {
	}

	protected People(List<T> people) {
		this.people = new ArrayList<>(people);
	}

	public List<T> getPeople() {
		return people;
	}

	public void setPeople(List<T> people) {
		this.people = people;
	}
}
