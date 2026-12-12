/*package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;

import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        int id1 = IdGenerator.getNextStudentId();
        int id2 = IdGenerator.getNextStudentId();

        System.out.println(id1);
        System.out.println(id2);

        do {

            // MAIN MENU

            System.out.println("\n===== LEARNTRACK MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine();


            switch (choice) {


                // STUDENT MANAGEMENT

                case 1: {

                    int studentChoice;

                    do {

                        System.out.println("\n===== STUDENT MENU =====");
                        System.out.println("1. Add Student");
                        System.out.println("2. Display Students");
                        System.out.println("3. Search Student");
                        System.out.println("4. Deactivate Student");
                        System.out.println("5. Back to Main Menu");

                        System.out.println("Enter your choice:");
                        studentChoice = scanner.nextInt();
                        scanner.nextLine();


                        switch (studentChoice) {


                            // ADD STUDENT

                            case 1: {

                                System.out.println("Enter Student ID:");
                                int id = scanner.nextInt();
                                scanner.nextLine();

                                System.out.println("Enter First Name:");
                                String firstName = scanner.nextLine();

                                System.out.println("Enter Last Name:");
                                String lastName = scanner.nextLine();

                                System.out.println("Enter Email:");
                                String email = scanner.nextLine();

                                System.out.println("Enter Batch:");
                                String batch = scanner.nextLine();
                                int studentId = IdGenerator.getNextStudentId();

                                Student student = new Student(id,firstName,lastName,email,batch);

                                studentService.addStudent(student);

                                break;
                            }


                            // DISPLAY STUDENTS

                            case 2: {

                                studentService.displayAllStudents();

                                break;
                            }


                            // SEARCH STUDENT

                            case 3: {

                                System.out.println("Enter Student ID:");
                                int id = scanner.nextInt();

                                Student student =
                                        studentService.findStudentById(id);

                                if (student != null) {

                                    System.out.println("Student Found!");
                                    System.out.println("ID: " + student.getId());
                                    System.out.println("Name: " + student.getDisplayName());
                                    System.out.println("Email: " + student.getEmail());
                                    System.out.println("Batch: " + student.getBatch());
                                    System.out.println("Active: " + student.isActive());

                                } else {

                                    System.out.println("Student not found!");
                                }

                                break;
                            }


                            // DEACTIVATE STUDENT

                            case 4: {

                                System.out.println("Enter Student ID:");
                                int id = scanner.nextInt();

                                studentService.deactivateStudent(id);

                                break;
                            }


                            case 5: {

                                System.out.println("Returning to Main Menu...");

                                break;
                            }


                            default: {

                                System.out.println("Invalid choice!");

                            }
                        }

                    } while (studentChoice != 5);

                    break;
                }



                // COURSE MANAGEMENT

                case 2: {

                    int courseChoice;

                    do {

                        System.out.println("\n===== COURSE MENU =====");
                        System.out.println("1. Add Course");
                        System.out.println("2. Display Courses");
                        System.out.println("3. Search Course");
                        System.out.println("4. Deactivate Course");
                        System.out.println("5. Activate Course");
                        System.out.println("6. Back to Main Menu");

                        System.out.println("Enter your choice:");
                        courseChoice = scanner.nextInt();
                        scanner.nextLine();


                        switch (courseChoice) {


                            // ADD COURSE

                            case 1: {

                                System.out.println("Enter Course ID:");
                                int id = scanner.nextInt();
                                scanner.nextLine();

                                System.out.println("Enter Course Name:");
                                String courseName = scanner.nextLine();

                                System.out.println("Enter Description:");
                                String description = scanner.nextLine();

                                System.out.println("Enter Duration in Weeks:");
                                int duration = scanner.nextInt();

                                int courseId = IdGenerator.getNextCourseId();

                                Course course = new Course(id,courseName,description, duration);

                                courseService.addCourse(course);

                                break;
                            }


                            // DISPLAY COURSES

                            case 2: {

                                courseService.displayAllCourses();

                                break;
                            }


                            // SEARCH COURSE

                            case 3: {

                                System.out.println("Enter Course ID:");
                                int id = scanner.nextInt();

                                Course course =
                                        courseService.findCourseById(id);

                                if (course != null) {

                                    System.out.println("Course Found!");
                                    System.out.println("ID: " + course.getId());
                                    System.out.println("Name: " + course.getCourseName());
                                    System.out.println("Description: " + course.getDescription());
                                    System.out.println("Duration: " + course.getDurationInWeeks());
                                    System.out.println("Active: " + course.isActive());

                                } else {

                                    System.out.println("Course not found!");
                                }

                                break;
                            }


                            // DEACTIVATE COURSE

                            case 4: {

                                System.out.println("Enter Course ID:");
                                int id = scanner.nextInt();

                                courseService.deactivateCourse(id);

                                break;
                            }


                            // ACTIVATE COURSE

                            case 5: {

                                System.out.println("Enter Course ID:");
                                int id = scanner.nextInt();

                                courseService.activateCourse(id);

                                break;
                            }


                            case 6: {

                                System.out.println("Returning to Main Menu...");

                                break;
                            }


                            default: {

                                System.out.println("Invalid choice!");

                            }
                        }

                    } while (courseChoice != 6);

                    break;
                }



                // ENROLLMENT MANAGEMENT

                case 3: {

                    int enrollmentChoice;

                    do {

                        System.out.println("\n===== ENROLLMENT MENU =====");
                        System.out.println("1. Add Enrollment");
                        System.out.println("2. Display Enrollments");
                        System.out.println("3. Search Enrollment");
                        System.out.println("4. Update Enrollment Status");
                        System.out.println("5. Back to Main Menu");

                        System.out.println("Enter your choice:");
                        enrollmentChoice = scanner.nextInt();
                        scanner.nextLine();


                        switch (enrollmentChoice) {


                            // ADD ENROLLMENT

                            case 1: {

                                System.out.println("Enter Student ID:");
                                int studentId = scanner.nextInt();

                                System.out.println("Enter Course ID:");
                                int courseId = scanner.nextInt();


                                int id = enrollmentService.generateEnrollmentId();

                                int enrollmentId = IdGenerator.getNextEnrollmentId();

                                Enrollment enrollment = new Enrollment(id,studentId,courseId,LocalDate.now());


                                enrollmentService.addEnrollment(enrollment);

                                break;
                            }


                            // DISPLAY ENROLLMENTS

                            case 2: {

                                enrollmentService.displayAllEnrollments();

                                break;
                            }


                            // SEARCH ENROLLMENT

                            case 3: {

                                System.out.println("Enter Enrollment ID:");
                                int id = scanner.nextInt();

                                scanner.nextLine();

                                System.out.print("Enter new status: ");
                                String status = scanner.nextLine().toUpperCase();

                                enrollmentService.updateEnrollmentStatus(updateId, status);
                                break;


                                Enrollment enrollment =
                                        enrollmentService.findEnrollmentById(id);


                                if (enrollment != null) {

                                    System.out.println("Enrollment Found!");
                                    System.out.println("Enrollment ID: " + enrollment.getId());
                                    System.out.println("Student ID: " + enrollment.getStudentId());
                                    System.out.println("Course ID: " + enrollment.getCourseId());
                                    System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
                                    System.out.println("Status: " + enrollment.getStatus());

                                } else {

                                    System.out.println("Enrollment not found!");
                                }

                                break;
                            }


                            // UPDATE ENROLLMENT STATUS

                            case 4: {

                                System.out.println("Enter Enrollment ID:");
                                int id = scanner.nextInt();
                                scanner.nextLine();

                                System.out.println("Enter new status (ACTIVE/COMPLETED/CANCELLED):");
                                String status = scanner.nextLine().toUpperCase();


                                if (status.equals("ACTIVE")
                                        || status.equals("COMPLETED")
                                        || status.equals("CANCELLED")) {

                                    enrollmentService.updateEnrollmentStatus(id, status);

                                } else {

                                    System.out.println("Invalid status!");
                                }

                                break;
                            }


                            case 5: {

                                System.out.println("Returning to Main Menu...");

                                break;
                            }


                            default: {

                                System.out.println("Invalid choice!");

                            }
                        }

                    } while (enrollmentChoice != 5);

                    break;
                }



                // EXIT

                case 4: {

                    System.out.println("Thank you for using LearnTrack!");

                    break;
                }


                default: {

                    System.out.println("Invalid choice!");

                }
            }

        } while (choice != 4);


        scanner.close();
    }
}
*/


package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;

import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;

import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();

    private static EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    private static Scanner scanner = new Scanner(System.in);


    // MAIN METHOD
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== LEARNTRACK MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    studentMenu();
                    break;

                case 2:
                    courseMenu();
                    break;

                case 3:
                    enrollmentMenu();
                    break;

                case 4:
                    System.out.println("Thank you for using LearnTrack!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        scanner.close();
    }


    // STUDENT MENU
    private static void studentMenu() {

        int choice;

        do {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Find Student");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter First Name: ");
                    String firstName = scanner.next();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.next();

                    System.out.print("Enter Email: ");
                    String email = scanner.next();

                    System.out.print("Enter Batch: ");
                    String batch = scanner.next();

                    Student student = new Student(
                            IdGenerator.generateStudentId(),
                            firstName,
                            lastName,
                            email,
                            batch
                    );

                    studentService.addStudent(student);
                    break;
                }

                case 2:
                    studentService.displayAllStudents();
                    break;

                case 3: {
                    System.out.print("Enter Student ID: ");
                    int searchId = scanner.nextInt();

                    Student foundStudent =
                            studentService.findStudentById(searchId);

                    if (foundStudent != null) {
                        System.out.println("Student Found!");
                        System.out.println("Name: " + foundStudent.getDisplayName());
                        System.out.println("Email: " + foundStudent.getEmail());
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Student ID: ");
                    int deactivateId = scanner.nextInt();

                    studentService.deactivateStudent(deactivateId);
                    break;
                }

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }


    // COURSE MENU
    private static void courseMenu() {

        int choice;

        do {
            System.out.println("\n===== COURSE MENU =====");
            System.out.println("1. Add Course");
            System.out.println("2. Display All Courses");
            System.out.println("3. Find Course");
            System.out.println("4. Deactivate Course");
            System.out.println("5. Activate Course");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Course Name: ");
                    String courseName = scanner.next();

                    System.out.print("Enter Description: ");
                    String description = scanner.next();

                    System.out.print("Enter Duration in Weeks: ");
                    int duration = scanner.nextInt();

                    Course course = new Course(
                            IdGenerator.generateCourseId(),
                            courseName,
                            description,
                            duration
                    );

                    courseService.addCourse(course);
                    break;
                }

                case 2:
                    courseService.displayAllCourses();
                    break;

                case 3: {
                    System.out.print("Enter Course ID: ");
                    int searchId = scanner.nextInt();

                    Course foundCourse =
                            courseService.findCourseById(searchId);

                    if (foundCourse != null) {
                        System.out.println("Course Found!");
                        System.out.println("Name: " + foundCourse.getCourseName());
                        System.out.println("Duration: " + foundCourse.getDurationInWeeks());
                    } else {
                        System.out.println("Course not found!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Course ID: ");
                    int deactivateId = scanner.nextInt();

                    courseService.deactivateCourse(deactivateId);
                    break;
                }

                case 5: {
                    System.out.print("Enter Course ID: ");
                    int activateId = scanner.nextInt();

                    courseService.activateCourse(activateId);
                    break;
                }

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }


    // ENROLLMENT MENU
    private static void enrollmentMenu() {

        int choice;

        do {
            System.out.println("\n===== ENROLLMENT MENU =====");
            System.out.println("1. Add Enrollment");
            System.out.println("2. Display All Enrollments");
            System.out.println("3. Find Enrollment");
            System.out.println("4. Update Enrollment Status");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Student ID: ");
                    int studentId = scanner.nextInt();

                    System.out.print("Enter Course ID: ");
                    int courseId = scanner.nextInt();

                    Enrollment enrollment = new Enrollment(
                            IdGenerator.generateEnrollmentId(),
                            studentId,
                            courseId,
                            LocalDate.now()
                    );

                    enrollmentService.addEnrollment(enrollment);
                    break;
                }

                case 2:
                    enrollmentService.displayAllEnrollments();
                    break;

                case 3: {
                    System.out.print("Enter Enrollment ID: ");
                    int searchId = scanner.nextInt();

                    Enrollment foundEnrollment =
                            enrollmentService.findEnrollmentById(searchId);

                    if (foundEnrollment != null) {
                        System.out.println("Enrollment Found!");
                        System.out.println("Student ID: " + foundEnrollment.getStudentId());
                        System.out.println("Course ID: " + foundEnrollment.getCourseId());
                        System.out.println("Status: " + foundEnrollment.getStatus());
                    } else {
                        System.out.println("Enrollment not found!");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Enrollment ID: ");
                    int updateId = scanner.nextInt();

                    System.out.println("1. ACTIVE");
                    System.out.println("2. COMPLETED");
                    System.out.println("3. CANCELLED");

                    System.out.print("Enter new status: ");
                    int statusChoice = scanner.nextInt();

                    if (statusChoice == 1) {
                        enrollmentService.updateEnrollmentStatus(
                                updateId, EnrollmentStatus.ACTIVE);
                    } else if (statusChoice == 2) {
                        enrollmentService.updateEnrollmentStatus(
                                updateId, EnrollmentStatus.COMPLETED);
                    } else if (statusChoice == 3) {
                        enrollmentService.updateEnrollmentStatus(
                                updateId, EnrollmentStatus.CANCELLED);
                    } else {
                        System.out.println("Invalid status choice!");
                    }
                    break;
                }

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}


