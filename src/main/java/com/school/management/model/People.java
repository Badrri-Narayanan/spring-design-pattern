package com.school.management.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class People<T extends Person> {
	@JsonProperty("data")
	private List<T> people = new ArrayList<>();

	protected People(List<T> people) {
		this.people = new ArrayList<>(people);
	}
}
