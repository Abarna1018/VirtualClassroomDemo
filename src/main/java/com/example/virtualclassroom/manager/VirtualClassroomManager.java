```java
package com.example.virtualclassroom.manager;

import com.example.virtualclassroom.models.Assignment;
import com.example.virtualclassroom.models.Classroom;
import com.example.virtualclassroom.models.Student;
import com.example.virtualclassroom.utils.CustomException;
import com.example.virtualclassroom.utils.LoggerUtil;
import com.example.virtualclassroom.utils.RetryUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class VirtualClassroomManager {
    private static final Logger logger = LoggerUtil.getLogger(VirtualClassroomManager.class.getName());
    private static volatile VirtualClassroomManager instance;
    private final Map<String, Classroom> classrooms;

    private VirtualClassroomManager() {
        if (instance != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance.");
        }
        classrooms = new HashMap<>();
        logger.info("VirtualClassroomManager initialized.");
    }

    public static VirtualClassroomManager getInstance() {
        if (instance == null) {
            synchronized (VirtualClassroomManager.class) {
                if (instance == null) {
                    instance = new VirtualClassroomManager();
                }
            }
        }
        return instance;
    }

    public void addClassroom(String name) throws CustomException {
        if (name == null || name.isEmpty()) throw new CustomException("Class name cannot be empty.");
        if (classrooms.containsKey(name)) throw new CustomException("Classroom already exists.");
        RetryUtil.retryOperation(() -> {
            classrooms.put(name, new Classroom(name));
            return null;
        }, 3, 1000);
        logger.info("Added classroom: " + name);
    }

    public void addStudent(String id, String className) throws CustomException {
        if (id == null || id.isEmpty() || className == null || className.isEmpty()) throw new CustomException("Student ID and class name cannot be empty.");
        Classroom classroom = getClassroom(className);
        RetryUtil.retryOperation(() -> {
            classroom.addStudent(new Student(id));
            return null;
        }, 3, 1000);
        logger.info("Added student " + id + " to " + className);
    }

    public void scheduleAssignment(String className, String details) throws CustomException {
        if (className == null || className.isEmpty() || details == null || details.isEmpty()) throw new CustomException("Class name and details cannot be empty.");
        Classroom classroom = getClassroom(className);
        RetryUtil.retryOperation(() -> {
            classroom.scheduleAssignment(new Assignment(details));
            return null;
        }, 3, 1000);
        logger.info("Scheduled assignment for " + className);
    }

    public void submitAssignment(String id, String className, String details) throws CustomException {
        if (id == null || id.isEmpty() || className == null || className.isEmpty() || details == null || details.isEmpty()) throw new CustomException("Student ID, class name, and details cannot be empty.");
        Classroom classroom = getClassroom(className);
        Student student = classroom.getStudent(id);
        Assignment assignment = classroom.getAssignment(details);
        RetryUtil.retryOperation(() -> {
            student.submitAssignment(assignment);
            return null;
        }, 3, 1000);
        logger.info("Submitted assignment by " + id + " in " + className);
    }

    public String listClassrooms() {
        return String.join(", ", classrooms.keySet());
    }

    public String listStudents(String className) throws CustomException {
        Classroom classroom = getClassroom(className);
        return classroom.listStudents();
    }

    public void removeClassroom(String name) throws CustomException {
        if (name == null || name.isEmpty()) throw new CustomException("Class name cannot be empty.");
        if (!classrooms.containsKey(name)) throw new CustomException("Classroom not found.");
        RetryUtil.retryOperation(() -> {
            classrooms.remove(name);
            return null;
        }, 3, 1000);
        logger.info("Removed classroom: " + name);
    }

    private Classroom getClassroom(String name) throws CustomException {
        Classroom classroom = classrooms.get(name);
        if (classroom == null) throw new CustomException("Classroom not found: " + name);
        return classroom;
    }
}
```