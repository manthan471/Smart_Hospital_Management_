package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Question;
import com.service.QuestionService;

@RestController
public class QuestionController {
	
	@Autowired
	private QuestionService service;
	
	@PostMapping("/question/add")
	public void add(@RequestBody Question q) {
		
		service.addQuestion(q);
		
	}
	
	@GetMapping("/question/getAll")
	public List<Question> getAll(){
		return service.getAll();
		
	}
	
	@GetMapping("/question/{id}")
	public Question getById(@PathVariable Long id) {
		return service.getById(id);
		
	}
	
	@GetMapping("/question/ByquizId/{id}")
	public List<Question> getAllQuestion(@PathVariable Long id){
		return service.getAllQuestionByQuizId(id);
	}

}
