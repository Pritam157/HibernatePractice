package org.example;

public class Certificate {
        private String course;
        private String duration;

    public Certificate(String course, String duration) {
        this.course = course;
        this.duration = duration;
    }

    public Certificate() {
        super();
    }

    public String getCourse() {
        return course;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Certificate{" +
                "course='" + course + '\'' +
                ", duration='" + duration + '\'' +
                '}';
    }
}
