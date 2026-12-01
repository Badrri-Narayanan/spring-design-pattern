package com.school.management.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.model.teacher.Teacher;
import com.school.management.model.teacher.Teachers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@RequiredArgsConstructor
public class TeacherRepository implements PeopleRepository {

	private final JdbcTemplate jdbcTemplate;

	@Override
	public String personType() {
		return "teacher";
	}

	@Override
	public People<? extends Person> findByName(String searchTerm) {
		log.info("fetching list of teachers matching '{}'", searchTerm);
		return new Teachers(jdbcTemplate.query(
				"select id, name, email, edu_qualification, years_of_exp from teachers where name like ?",
				(rs, rowNum) -> new Teacher(rs.getString("name"), rs.getString("edu_qualification"),
						rs.getString("email"), rs.getInt("years_of_exp"), rs.getInt("id")),
				NameSearch.containsPattern(searchTerm)));
	}
}
