package com.example.quizapp.model;

import jakarta.persistence.Entity;


public class Response {

    private Integer id;
    private Integer response;

    public Response(Integer id, Integer response) {
        this.id = id;
        this.response = response;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
   }

    public Integer getResponse() {
        return response;
    }

    public void setResponse(Integer response) {
        this.response = response;
    }

    public String getOptionsByResponse(Question question) {
        switch (this.response) {
            case 1:
                return question.getOption1();
            case 2:
                return question.getOption2();
            case 3:
                return question.getOption3();
            case 4:
                return question.getOption4();
            default:
                throw new IllegalArgumentException("Invalid option index: " + response);
        }
    }
}
