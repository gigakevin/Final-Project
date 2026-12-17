package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;


    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment a : assignments) {
            a.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }


    public boolean isAssignmentWeightValid() {
        double sum = 0.0;
        for (Assignment a : assignments) {
            sum += a.getWeight();
        }
        return Math.abs(sum - 100.0) < 0.0001;
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId() : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0.0;
            for (Assignment a : assignments) {
                Integer score = (i < a.getScores().size()) ? a.getScores().get(i) : null;
                if (score != null) {
                    weightedSum += score * (a.getWeight() / 100.0);
                }
            }
            averages[i] = (int) Math.round(weightedSum);
        }
        return averages;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (Assignment a : assignments) {
            a.generateRandomScore();
        }
        int[] studentAverages = calcStudentsAverage();
        for (int i = 0; i < studentAverages.length; i++) {
            finalScores.set(i, studentAverages[i]);
        }
    }

    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);
        System.out.printf("%-24s", "");
        for (Assignment a : assignments) {
            System.out.printf("%15s", a.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-24s", registeredStudents.get(i).getStudentName());
            for (Assignment a : assignments) {
                Integer s = a.getScores().get(i);
                System.out.printf("%15s", s == null ? "N/A" : s);
            }
            Integer fs = finalScores.get(i);
            System.out.printf("%15s%n", fs == null ? "N/A" : fs);
        }

        System.out.printf("%-24s", "Average");
        for (Assignment a : assignments) {
            System.out.printf("%15.0f", a.calcAssignmentAvg());
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%.1f credits, %s)", courseId, courseName, credits, deptName);
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        StringBuilder studentsStr = new StringBuilder("[");
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr.append(registeredStudents.get(i).toSimplifiedString());
            if (i < registeredStudents.size() - 1) studentsStr.append(", ");
        }
        studentsStr.append("]");

        return String.format(
                "Course{id='%s', name='%s', credits=%.1f, department='%s', assignments=%s, registeredStudents=%s, assignmentWeightValid=%b}",
                courseId, courseName, credits, deptName, assignments, studentsStr, isAssignmentWeightValid()
        );
    }
}
