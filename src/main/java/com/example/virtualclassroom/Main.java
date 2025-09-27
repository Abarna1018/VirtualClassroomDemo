```java
package com.example.virtualclassroom;

import com.example.virtualclassroom.manager.VirtualClassroomManager;
import com.example.virtualclassroom.utils.CustomException;
import com.example.virtualclassroom.utils.LoggerUtil;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = LoggerUtil.getLogger(Main.class.getName());
    private static final Scanner scanner = new Scanner(System.in);
    private static final VirtualClassroomManager manager = VirtualClassroomManager.getInstance();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Virtual Classroom Manager ===");
            System.out.println("Commands:");
            System.out.println("add_classroom <name>");
            System.out.println("add_student <id> <class_name>");
            System.out.println("schedule_assignment <class_name> <details>");
            System.out.println("submit_assignment <student_id> <class_name> <details>");
            System.out.println("list_classrooms");
            System.out.println("list_students <class_name>");
            System.out.println("remove_classroom <name>");
            System.out.println("exit");
            System.out.print("Enter command: ");

            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split(" ", 2);
            String command = parts[0];
            String params = parts.length > 1 ? parts[1] : "";

            try {
                switch (command) {
                    case "add_classroom":
                        addClassroom(params);
                        break;
                    case "add_student":
                        addStudent(params);
                        break;
                    case "schedule_assignment":
                        scheduleAssignment(params);
                        break;
                    case "submit_assignment":
                        submitAssignment(params);
                        break;
                    case "list_classrooms":
                        listClassrooms();
                        break;
                    case "list_students":
                        listStudents(params);
                        break;
                    case "remove_classroom":
                        removeClassroom(params);
                        break;
                    case "exit":
                        logger.info("Exiting application.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid command.");
                }
            } catch (CustomException e) {
                logger.severe("Error: " + e.getMessage());
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                logger.severe("Unexpected error: " + e.getMessage());
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void addClassroom(String params) throws CustomException {
        if (params.isEmpty()) throw new CustomException("Class name required.");
        manager.addClassroom(params);
        System.out.println("Classroom " + params + " has been created.");
    }

    private static void addStudent(String params) throws CustomException {
        String[] args = params.split(" ", 2);
        if (args.length < 2) throw new CustomException("Student ID and class name required.");
        String id = args[0];
        String className = args[1];
        manager.addStudent(id, className);
        System.out.println("Student " + id + " has been enrolled in " + className + ".");
    }

    private static void scheduleAssignment(String params) throws CustomException {
        String[] args = params.split(" ", 2);
        if (args.length < 2) throw new CustomException("Class name and assignment details required.");
        String className = args[0];
        String details = args[1];
        manager.scheduleAssignment(className, details);
        System.out.println("Assignment for " + className + " has been scheduled.");
    }

    private static void submitAssignment(String params) throws CustomException {
        String[] args = params.split(" ", 3);
        if (args.length < 3) throw new CustomException("Student ID, class name, and assignment details required.");
        String id = args[0];
        String className = args[1];
        String details = args[2];
        manager.submitAssignment(id, className, details);
        System.out.println("Assignment submitted by Student " + id + " in " + className + ".");
    }

    private static void listClassrooms() {
        System.out.println("Classrooms: " + manager.listClassrooms());
    }

    private static void listStudents(String params) throws CustomException {
        if (params.isEmpty()) throw new CustomException("Class name required.");
        System.out.println("Students in " + params + ": " + manager.listStudents(params));
    }

    private static void removeClassroom(String params) throws CustomException {
        if (params.isEmpty()) throw new CustomException("Class name required.");
        manager.removeClassroom(params);
        System.out.println("Classroom " + params + " has been removed.");
    }
}
```