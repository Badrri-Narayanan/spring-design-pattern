package com.school.management.repositories;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.model.student.Student;
import com.school.management.model.student.Students;

@Repository
public class StudentRepository implements DaoRepository {
	private static final Logger log = LoggerFactory.getLogger(StudentRepository.class);
	
	private final JdbcTemplate jdbcTemplate;

	public StudentRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
	public String modelName() {
		return "student";
	}

	@Override
	public People<? extends Person> getAll(String searchTerm) {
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
