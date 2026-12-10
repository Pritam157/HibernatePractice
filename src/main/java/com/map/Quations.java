package com.map;

import javax.persistence.*;

@Entity
public class Quations {
    @Id
    @Column(name = "question_id")
    private int quationId;
    private String string;

    @OneToOne
    @JoinColumn(name = "answer_id")
    private Answer answer;


    public Quations(int quationId, String string, Answer answer) {
        this.quationId = quationId;
        this.string = string;
        this.answer = answer;
    }


    public Quations() {
    }

    public int getQuationId() {
        return quationId;
    }

    public void setQuationId(int quationId) {
        this.quationId = quationId;
    }

    public String getString() {
        return string;
    }

    public void setString(String string) {
        this.string = string;
    }

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "Quations{" +
                "quationId=" + quationId +
                ", string='" + string + '\'' +
                ", answer=" + answer +
                '}';
    }
}
