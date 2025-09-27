```java
package com.example.virtualclassroom.models;

import com.example.virtualclassroom.utils.CustomException;
import com.example.virtualclassroom.utils.LoggerUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class Classroom {
    private static final Logger logger = LoggerUtil.getLogger(Classroom.class.getName());
    private final String name;
    private final Map<String, Student> students;
    private final Map<String, Assignment> assignments;

    public Classroom(String name) {
        this.name = name;
        this.students = new HashMap<>();
        this.assignments = new HashMap<>();
        logger.info("Created classroom: " + name);
    }

    public void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null.");
        if (students.containsKey(student.getId())) throw new IllegalArgumentException("Student already enrolled.");
        students.put(student.getId(), student);
    }

    public void scheduleAssignment(Assignment assignment) {
        if (assignment == null) throw new IllegalArgumentException("Assignment cannot be null.");
        if (assignments.containsKey(assignment.getDetails())) throw new IllegalArgumentException("Assignment already scheduled.");
        assignments.put(assignment.getDetails(), assignment);
    }

    public Student getStudent(String id) throws CustomException {
        Student student = students.get(id);
        if (student == null) throw new CustomException("Student not found: " + id);
        return student;
    }

    public Assignment getAssignment(String details) throws CustomException {
        Assignment assignment = assignments.get(details);
        if (assignment == null) throw new CustomException("Assignment not found: " + details);
        return assignment;
    }

    public String listStudents() {
        return String.join(", ", students.keySet());
    }
}
```