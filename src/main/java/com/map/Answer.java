package com.map;

//import javax.persistence.*;

import jakarta.persistence.*;

@Entity
public class Answer {
    @Id
    @Column(name="answer_id")
    private int answerId;
    private String answer;

    @ManyToOne
    private Quations quations;

    public Answer(Quations quations, String answer, int answerId) {
        this.quations = quations;
        this.answer = answer;
        this.answerId = answerId;
    }

    public Quations getQuations() {
        return quations;
    }

    public void setQuations(Quations quations) {
        this.quations = quations;
    }

    public Answer(int answerId, String answer) {
        this.answerId = answerId;
        this.answer = answer;
    }


    public Answer() {
    }

    public int getAnswerId() {
        return answerId;
    }

    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "Answer{" +
                "answerId=" + answerId +
                ", answer='" + answer + '\'' +
                '}';
    }
}
