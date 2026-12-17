package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.*;

@EqualsAndHashCode
@Getter
@Setter
/**
 * Class of Course
 * @author Vasilios Haralabopoulos
 */
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department, List<Assignment> assignments) {
        this.courseId = String.format("C%s%02d", department.getDepartmentName(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = assignments;
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * Checks if the weights of all assignments is equal to 100% of the classes grades (isn't missing or overshooting)
     * @return Whether the weights add to 100%
     */
    public boolean isAssignmentWeightValid() {
        double total = 0;
        boolean result = false;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        if (total == 100.0) {
            result = true;
        }

        return result;
    }

    /**
     * Registers a student to the course's list of registeredStudents and registers the course to the student's
     * registeredCourses. Additionally, adds a assignment and sets it to null.
     * @param student The student to be added
     * @return True if process goes through and False if the student is already registered
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Calculates the average for all students in a course
     * @return The averages in the course
     */
    public int[] calcStudentsAverage() {
        int studentCount = registeredStudents.size();
        int[] averages = new int[studentCount];

        for (int i = 0; i < studentCount; i++) {
            int sum = 0;

            for (int I = 0; I < assignments.size(); I++) {
                sum += (int) (assignments.indexOf(I) * assignments.get(I).getWeight());
                sum /= assignments.size();
            }

            averages[i] = sum;
        }

        return averages;
    }

    /**
     * Adds a new assignment, making everyone's score null
     * @param assignmentName The name of the assignment
     * @param weight The weight of the assignment
     * @return True, meaning the addition was successful
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment newAssignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            newAssignment.getScores().add(null);
        }

        assignments.add(newAssignment);

        return true;
    }

    /**
     * Generates random scores for each student on each assignment, then calculates the average for each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        for (int i = 0; i < getRegisteredStudents().size(); i++) {
            double finalScores = calcStudentsAverage()[i];
        }
    }

    /**
     * Displays the scores of each student for each assignment as well as final scores and assignment averages.
     * Additionally, it will display the specified course with it's courseId
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);

        System.out.printf("%-30s\n", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");

        int[] finalScores = calcStudentsAverage();

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-30s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                int score = assignment.getScores().get(i);

                System.out.printf("%15d", score);
            }
            System.out.printf("%15d\n", finalScores[i]);
        }

        System.out.printf("%-30s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                '}';
    }

    @Override
    public String toString() {
        Student student = (Student) getRegisteredStudents();

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department.getDepartmentName() +
                ", assignments=" + assignments +
                ", registeredStudentsId=" + student.getStudentId() +
                ", registeredStudentsName=" + student.getStudentName() +
                ", registeredStudentsDepartment=" + student.getDepartment().getDepartmentName() +
                ", isAssignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }
}
