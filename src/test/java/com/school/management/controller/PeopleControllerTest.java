package com.school.management.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.school.management.exception.UnknownPersonTypeException;
import com.school.management.model.student.Student;
import com.school.management.model.student.Students;
import com.school.management.service.PeopleService;

@WebMvcTest(PeopleController.class)
class PeopleControllerTest {

	@Autowired
	MockMvc mockMvc;

	@MockitoBean
	PeopleService peopleService;

	@Test
	void returnsPeopleUnderDataWithSearchTermPassedThrough() throws Exception {
		Student viola = new Student(1, "Viola Byrd", LocalDate.of(1998, 2, 22), "viola@example.com", "Class 8");
		when(peopleService.getAllEntities("student", "vio")).thenAnswer(invocation -> new Students(List.of(viola)));

		mockMvc.perform(get("/api/student/all").param("searchTerm", "vio"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].name").value("Viola Byrd"))
				.andExpect(jsonPath("$.data[0].date_of_birth").value("1998-02-22"))
				.andExpect(jsonPath("$.data[0].roll_number").value(1));
	}

	@Test
	void unknownModelReturns404WithMessage() throws Exception {
		when(peopleService.getAllEntities("parent", null)).thenThrow(new UnknownPersonTypeException("Unknown person type: parent"));

		mockMvc.perform(get("/api/parent/all"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Unknown person type: parent"));
	}
}
