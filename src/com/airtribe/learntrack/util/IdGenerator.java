/*package com.airtribe.learntrack.util;

public class IdGenerator {

        private static int studentIdCounter = 1;
        private static int courseIdCounter = 1;
        private static int enrollmentIdCounter = 1;

        public static int getNextStudentId() {
            return ++studentIdCounter;
        }

        public static int getNextCourseId() {
            return ++courseIdCounter;
        }

        public static int getNextEnrollmentId() {
            return ++enrollmentIdCounter;
        }
}
*/



package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentCounter = 1;
    private static int courseCounter = 1;
    private static int enrollmentCounter = 1;

    // Generate Student ID
    public static int generateStudentId() {
        return studentCounter++;
    }

    // Generate Course ID
    public static int generateCourseId() {
        return courseCounter++;
    }

    // Generate Enrollment ID
    public static int generateEnrollmentId() {
        return enrollmentCounter++;
    }
}
