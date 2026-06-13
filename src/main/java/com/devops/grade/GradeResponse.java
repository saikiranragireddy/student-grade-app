package com.devops.grade;

public class GradeResponse {
    private String name;
    private int marks;
    private String grade;
    private String result;

    public GradeResponse(String name, int marks, String grade, String result) {
        this.name = name;
        this.marks = marks;
        this.grade = grade;
        this.result = result;
    }

    public String getName() { return name; }
    public int getMarks() { return marks; }
    public String getGrade() { return grade; }
    public String getResult() { return result; }
}
