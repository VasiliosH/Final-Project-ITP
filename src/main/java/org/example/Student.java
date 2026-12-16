package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@EqualsAndHashCode
@Getter
@Setter
/**
 * Class of Student
 * @author Vasilios Haralabopoulos
 */
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    public enum Gender {
        MALE, FEMALE
    }

    private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = studentName;
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new List<Course>();
    }

    /**
     * Unless already listed, adds the inputted course to the student's registeredCourses list and adds the student to
     * the course's registeredStudents list. Additionally, gives the student "null" for all the course's assignments.
     * @param course The inserted course to be added
     * @return False if course is already listed, True if the addition is successful
     */
    public boolean registerCourse(Course course) {
        ArrayList<Course> registeredCourses = new ArrayList<>();

        if (registeredCourses.get(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.registeredStudent.add(this.studentId);
        course.registeredStudent.add(this.studentName);

        for (int i = 0; i < course.getAssignments().size(); i++) {
            course.getAssignments().get(i).getScores().add(null);
        }

        return true;
    }

    /**
     * Unless not listed, removes the inputted course from the student's registeredCourses list and removes the student
     * from the course's registeredStudents list.
     * @param course The inserted course to be removed
     * @return False if course is not listed, True if the removing is successful
     */
    public boolean dropCourse(Course course) {
        ArrayList<Course> registeredCourses = new ArrayList<>();

        if (!registeredCourses.get(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.registeredStudent.remove(this.studentId);
        course.registeredStudent.remove(this.studentName);

        return true;
    }

    /**
     * Makes a student into a String, but only includes the id, name and department.
     * @return The String version of student
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department=" + department +
                '}';
    }

    @Override
    /**
     * Makes a student into a String, including all the different sections.
     * @return The String version of student
     */
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + registeredCourses +
                '}';
    }
}
