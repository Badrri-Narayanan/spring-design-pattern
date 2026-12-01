package com.school.management.model.student;

import java.util.List;

import com.school.management.model.People;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Students extends People<Student> {
	public Students(List<Student> students) {
		super(students);
	}
}
