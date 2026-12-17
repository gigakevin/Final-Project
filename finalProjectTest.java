package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class finalProjectTest {

    @Test
    void testToTitleCase() {
        String result = Util.toTitleCase("kevin");
        String expected = "Kevin";
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid() {
        boolean result = Address.isPostalCodeValid("A1B2C3");
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        address.setPostalCode("h3z2y7");
        String result = address.getPostalCode();
        String expected = "H3Z2Y7";
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid() {
        boolean result = Department.isDepartmentNameValid("Computer Science");
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName() {
        Department dept = new Department("Math");
        dept.setDepartmentName("computer science");
        String result = dept.getDepartmentName();
        String expected = "Computer Science";
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming 1", 3.0, dept);

        boolean result = student.registerCourse(course);
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);
        Course course = new Course("Programming 1", 3.0, dept);
        student.registerCourse(course);

        boolean result = student.dropCourse(course);
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testStudentToSimplifiedString() {
        Department dept = new Department("Computer Science");
        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);

        String result = student.toSimplifiedString();
        String expected = student.getStudentId() + " - Kevin (Computer Science)";
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg() {
        Assignment a = new Assignment("Assignment01", 25.0);
        a.getScores().add(80);
        a.getScores().add(90);

        double result = a.calcAssignmentAvg();
        double expected = 85.0;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore() {
        Assignment a = new Assignment("Assignment01", 25.0);
        a.getScores().add(null);
        a.generateRandomScore();

        int score = a.getScores().get(0);
        boolean result = score >= 0 && score <= 100;
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);

        boolean result = course.isAssignmentWeightValid();
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);
        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);

        boolean result = course.registerStudent(student);
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testAddAssignment() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);

        boolean result = course.addAssignment("Assignment01", 50);
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);

        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);
        course.registerStudent(student);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] result = course.calcStudentsAverage();
        int[] expected = {86};
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testGenerateScores() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);
        course.addAssignment("Assignment01", 100);

        Student student = new Student("Kevin", Student.Gender.MALE, null, dept);
        course.registerStudent(student);
        course.generateScores();

        boolean result = course.getFinalScores().get(0) != null;
        boolean expected = true;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCourseToSimplifiedString() {
        Department dept = new Department("Computer Science");
        Course course = new Course("Programming 1", 3.0, dept);

        String result = course.toSimplifiedString();
        String expected = course.getCourseId() + " - Programming 1 (3.0 credits, Computer Science)";
        Assertions.assertEquals(expected, result);
    }
}
