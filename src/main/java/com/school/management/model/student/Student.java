package com.school.management.model.student;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.school.management.model.Person;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student implements Person {
	@JsonProperty("roll_number")
	private int rollNumber;

	@JsonProperty("name")
	private String name;

	@JsonProperty("date_of_birth")
	private LocalDate dateOfBirth;

	@JsonProperty("email")
	private String email;

	@JsonProperty("current_grade")
	private String currentGrade;
}
