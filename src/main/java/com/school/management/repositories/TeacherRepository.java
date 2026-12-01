package com.school.management.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.school.management.model.People;
import com.school.management.model.Person;
import com.school.management.model.teacher.Teacher;
import com.school.management.model.teacher.Teachers;

@Repository
public class TeacherRepository implements DaoRepository {
	private static final Logger log = LoggerFactory.getLogger(TeacherRepository.class);

	private final JdbcTemplate jdbcTemplate;

	public TeacherRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
	public String modelName() {
		return "teacher";
	}

	@Override
	public People<? extends Person> getAll(String searchTerm) {
		log.info("fetching list of teachers matching '{}'", searchTerm);
		return new Teachers(jdbcTemplate.query(
				"select id, name, email, edu_qualification, years_of_exp from teachers where name like ?",
				(rs, rowNum) -> new Teacher(rs.getString("name"), rs.getString("edu_qualification"),
						rs.getString("email"), rs.getInt("years_of_exp"), rs.getInt("id")),
				NameSearch.containsPattern(searchTerm)));
	}
}
