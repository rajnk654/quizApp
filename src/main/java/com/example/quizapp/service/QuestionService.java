package com.example.quizapp.service;

import com.example.quizapp.Dao.QuestionRepo;
import com.example.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);

    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionRepo.findByCategoryContainingIgnoreCase(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(questionRepo.findByCategoryContainingIgnoreCase(category), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionRepo.save(question); // If id is null, inserts new record
            return new ResponseEntity<>("Question added successfully!", HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("An Error Occured During Inserting Data", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> updateQuestion(Integer id, Question updateQuestion) {
        try {
            Optional<Question> existingQuestion = questionRepo.findById(id);
            if (existingQuestion.isPresent()) {
                Question question = existingQuestion.get();
                question.setQuestionTitle(existingQuestion.get().getQuestionTitle());
                question.setOption1(existingQuestion.get().getOption1());
                question.setOption2(existingQuestion.get().getOption2());
                question.setOption3(existingQuestion.get().getOption3());
                question.setOption4(existingQuestion.get().getOption4());
                question.setDifficultylevel(existingQuestion.get().getDifficultylevel());
                question.setCategory(existingQuestion.get().getCategory());

                questionRepo.save(question);
            }
            return new ResponseEntity<String>("Question Updated Successfully", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<String>("Someting went wrong we attemption updation", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> deleteQuestion(Integer id) {
        try {
            if (questionRepo.existsById(id)) {
                questionRepo.deleteById(id);
                return new ResponseEntity<>("Deleted Question Successfully", HttpStatus.OK);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Something went wrong while deleting question",HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
