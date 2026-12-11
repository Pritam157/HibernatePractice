package com.map;

//import javax.persistence.*;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Quations {
    @Id
    @Column(name = "question_id")
    private int quationId;
    private String string;

    @OneToMany(mappedBy = "quations")
    List<Answer> answers;

    public Quations(int quationId, String string, List<Answer> answers) {
        this.quationId = quationId;
        this.string = string;
        this.answers = answers;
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

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

}
