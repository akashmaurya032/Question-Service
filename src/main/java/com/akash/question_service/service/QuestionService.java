package com.akash.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.akash.question_service.Repo.QuestionDAO;
import com.akash.question_service.model.Question;
import com.akash.question_service.model.Response;

@Service
public class QuestionService {


	@Autowired
	QuestionDAO qdao;

	
	public ResponseEntity<String> addQuestion(Question question){
		qdao.save(question);
		return new ResponseEntity<String>("Success", HttpStatus.CREATED);
	}
	
	 public ResponseEntity<List<Question>> getAllQuestions() {
	        try {
	            return new ResponseEntity<>(qdao.findAll(), HttpStatus.OK);
	        }catch (Exception e){
	            e.printStackTrace();
	        }
	        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	    }
	 
	 public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
	        try {
	            return new ResponseEntity<>(qdao.findByCategory(category),HttpStatus.OK);
	        }catch (Exception e){
	            e.printStackTrace();
	        }
	        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

	    }
	
	 public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
	        List<Integer> questions = qdao.findRandomQuestionsByCategory(categoryName, numQuestions);
	        return new ResponseEntity<>(questions, HttpStatus.OK);
	        
	    }

	    public ResponseEntity<List<Question>> getQuestionsFromId(List<Integer> questionIds) {
	        List<Question> questions = new ArrayList<>();

	        for(Integer id : questionIds){
	            Question ques = qdao.findById(id).get();
	            Question tmpQues = new Question(ques.getId(), ques.getQuestionTitle() ,ques.getOption1(), ques.getOption2(), ques.getOption3(), ques.getOption4(), null, ques.getDifficultylevel(), ques.getCategory());
	            questions.add(tmpQues);
	            
	        }

	        return new ResponseEntity<>(questions, HttpStatus.OK);
	    }

	    public ResponseEntity<Integer> getScore(List<Response> responses) {


	        int right = 0;

	        for(Response response : responses){
	            Question question = qdao.findById(response.getId()).get();
	            if(response.getResponse().equals(question.getRightAnswer()))
	                right++;
	        }
	        return new ResponseEntity<>(right, HttpStatus.OK);
	    }
	    
	    
	
}
