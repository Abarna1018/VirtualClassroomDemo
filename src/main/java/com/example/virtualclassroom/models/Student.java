```java
package com.example.virtualclassroom.models;

import com.example.virtualclassroom.utils.LoggerUtil;

import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;

public class Student {
    private static final Logger logger = LoggerUtil.getLogger(Student.class.getName());
    private final String id;
    private final Set<Assignment> submittedAssignments;

    public Student(String id) {
        this.id = id;
        this.submittedAssignments = new HashSet<>();
        logger.info("Created student: " + id);
    }

    public String getId() {
        return id;
    }

    public void submitAssignment(Assignment assignment) {
        if (assignment == null) throw new IllegalArgumentException("Assignment cannot be null.");
        if (submittedAssignments.contains(assignment)) throw new IllegalArgumentException("Assignment already submitted.");
        submittedAssignments.add(assignment);
    }
}
```