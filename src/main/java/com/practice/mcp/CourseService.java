package com.practice.mcp;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class CourseService {
	
	private static final Logger logger = LoggerFactory.getLogger(CourseService.class);
	private List<Course> courses = new ArrayList<>();
	
	@Tool(name = "coursehub_get_courses", description = "Get all the avaialable courses from course hub")
	public List<Course> getCourses() {
		return courses;
	}
	
	@Tool(name = "coursehub_get_course_by_title", description = "Get courses from course hub that matches the title")
	public List<Course> getCoureByTitle(String title) {
		return courses.stream().filter(courses -> courses.title().contains(title)).toList();
	}
	
	@PostConstruct
	public void init() {
		courses.addAll(List.of(
			new Course("Learning AI: Model Context Protocol", "https://learnmcp.com"),
			new Course("Learn AI: GEN AI", "https://ai.com"),
			new Course("Learn Programming: Java", "https://java.com"),
			new Course("Learn Programming: Python", "https://python.com")
		));
	}
	
}
