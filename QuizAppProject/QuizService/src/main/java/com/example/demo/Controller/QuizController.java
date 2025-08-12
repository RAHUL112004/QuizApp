package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Quiz.QuestionWrapper;
import com.example.demo.Service.QuizService;

@RestController
@RequestMapping("Quiz")
public class QuizController{
	
	@Autowired
	QuizService quizservice;
   
	@PostMapping("create")
	public ResponseEntity<String>CreateQuiz(@RequestParam String category, @RequestParam int numQ,@RequestParam String title){
		return quizservice.createQuiz(category,numQ,title);
	}
	
//	@GetMapping("get/{id}")
//	public ResponseEntity<List<QuestionWrapper>> GetQustion(@PathVariable int id ){
//		return quizservice.GetQuestions(id);
//	}
	
	
}
