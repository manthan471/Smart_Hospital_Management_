package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.QuestionRepository;
import com.model.Question;

@Service
public class QuestionService {
	
	@Autowired
	private QuestionRepository repo;
	
	public void addQuestion(Question q) {
		repo.save(q);
		
	}
	
	public List<Question> getAll(){
	return	repo.findAll();
		
	}
	
	public Question getById(Long id) {
		Question q = repo.findById(id).get();
		
		return q;
		
	}
	
	public List<Question> getAllQuestionByQuizId(Long id){
		return repo.findByQuizId(id);
	}

}
