package com.school.management.repository;

import java.time.LocalDate;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.model.student.Student;
import com.school.management.model.student.Students;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@RequiredArgsConstructor
public class StudentRepository implements PeopleRepository {
	private final JdbcTemplate jdbcTemplate;

	@Override
	public String personType() {
		return "student";
	}

	@Override
	public People<? extends Person> findByName(String searchTerm) {
		log.info("fetching list of students matching '{}'", searchTerm);
		return new Students(jdbcTemplate.query(
				"select id, name, email, current_grade, date_of_birth from students where name like ?",
				(rs, rowNum) -> new Student(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getObject("date_of_birth", LocalDate.class),
						rs.getString("email"),
						rs.getString("current_grade")),
				NameSearch.containsPattern(searchTerm)));
	}
}
