package com.school.management.model.teacher;

import java.util.List;

import com.school.management.model.People;

public class Teachers extends People<Teacher> {
	public Teachers() {
	}

	public Teachers(List<Teacher> teachers) {
		super(teachers);
	}
}
