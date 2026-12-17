package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId;

    public enum Gender {
        MALE, FEMALE
    }

    public Student (String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        return true;
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("%s - %s (%s)", studentId, studentName, deptName);
    }

    @Override
    public String toString() {
        StringBuilder coursesStr = new StringBuilder("[");
        for (int i = 0; i < registeredCourses.size(); i++) {
            Course c = registeredCourses.get(i);
            String cDept = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : "N/A";
            coursesStr.append(String.format("%s: %s (%s)", c.getCourseId(), c.getCourseName(), cDept));
            if (i < registeredCourses.size() - 1) {
                coursesStr.append(", ");
            }
        }
        coursesStr.append("]");

        return String.format(
                "Student{id='%s', name='%s', gender=%s, address=%s, department=%s, registeredCourses=%s}",
                studentId, studentName, gender, address, department, coursesStr
        );
    }
}
