package com.devops.grade;

import org.springframework.web.bind.annotation.*;

@RestController
public class GradeController {

    @GetMapping("/health")
    public String health() {
        return "Student Grade App is running!";
    }

    @PostMapping("/grade")
    public GradeResponse calculateGrade(@RequestBody GradeRequest request) {
        int marks = request.getMarks();
        String grade;
        String result;

        if (marks >= 90) {
            grade = "A+"; result = "Pass";
        } else if (marks >= 80) {
            grade = "A";  result = "Pass";
        } else if (marks >= 70) {
            grade = "B";  result = "Pass";
        } else if (marks >= 60) {
            grade = "C";  result = "Pass";
        } else if (marks >= 50) {
            grade = "D";  result = "Pass";
        } else {
            grade = "F";  result = "Fail";
        }

        return new GradeResponse(request.getName(), marks, grade, result);
    }
}
