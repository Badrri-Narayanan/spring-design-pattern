package com.school.management.model.teacher;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.school.management.model.Person;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher implements Person {
	@JsonProperty("name")
	private String name;

	@JsonProperty("educational_qualification")
	private String educationalQualification;

	@JsonProperty("email")
	private String email;

	@JsonProperty("years_of_experience")
	private int yearsOfExperience;

	@JsonProperty("employee_number")
	private int employeeNumber;
}
