package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.aspectj.weaver.patterns.TypePatternQuestions.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Controller.QuizController;
import com.example.demo.Quiz.QuestionWrapper;
import com.example.demo.Quiz.Quiz;
import com.example.demo.Quizdao.Quizdao;

import feign.QuizFeign;


@Service
public class QuizService {
	
	@Autowired
	Quizdao quizdao;
	
//	@Autowired
//	Questiondao questiondao;
	
	@Autowired
	QuizFeign quizfeign;

	public ResponseEntity<String> createQuiz(String category, int numQ,String title) {
		
      List<Integer> questions=quizfeign.getQuestionForQuiz(category).getBody();
      Quiz quiz= new Quiz();
      quiz.setTitle(title);
      quiz.setQuestion(questions);
      quizdao.save(quiz);
		
		
		return new ResponseEntity<>("Sucess",HttpStatus.CREATED);
	}

//	public ResponseEntity<List<QuestionWrapper>> GetQuestions(int id) {
//	    Optional<Quiz> quiz=quizdao.findById(id);
//	    List<Question> questionsFromDB =quiz.get().getQuestion();
//	    List<QuestionWrapper> questionForUser= new ArrayList<>();
//	    for(Question q: questionsFromDB) {
//	    	QuestionWrapper qw= new QuestionWrapper(q.getId(),q.getQuestion(), q.getOption1(), q.getOption2(), q.getOption3(),q.getOption4());
//	    			questionForUser.add(qw);
//	    }
//	    
//	    return new ResponseEntity<>(questionForUser,HttpStatus.OK);
//	}

	
	
    
}
