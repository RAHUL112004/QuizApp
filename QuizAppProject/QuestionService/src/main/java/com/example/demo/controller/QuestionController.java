package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Question.Question;
import com.example.demo.Question.QuestionWrapper;
import com.example.demo.Service.QuestionService;
import java.util.*;

@RestController
@RequestMapping("Question")
public class QuestionController {
    
	@Autowired
	QuestionService questionservice;
	
	@GetMapping("allquestion")
	public  ResponseEntity<List<Question>> getallQuestion() {
		return questionservice.getallquestion();
	}
	
	@GetMapping("category/{category}")
	public List<Question> getQuestionbyCategory(@PathVariable String category){
		return questionservice.getallquestionbyCategory(category);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestions(@RequestBody Question question) {
		return questionservice.addQuestion(question);
	}
	
	@DeleteMapping("delete/{id}")
	public String deleteQuetions(@PathVariable int id) {
		return questionservice.deleteQuestion(id);
	}
	
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String category){
		return questionservice.getQuestions(category);
	}
	
	@PostMapping("getQuestion")
	public ResponseEntity<List<QuestionWrapper>> getQuestion(@RequestBody List<Integer> question){
		return questionservice.getQuestionById(question);
	}
	
}
