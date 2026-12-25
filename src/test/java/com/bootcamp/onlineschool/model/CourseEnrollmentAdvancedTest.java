package com.bootcamp.onlineschool.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

@DisplayName("Course Enrollment Advanced Tests")
public class CourseEnrollmentAdvancedTest {
    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("CS101", "Java", 3, "Dr. Smith", 3);
    }

    @Nested
    @DisplayName("Capacity Tests")
    class CapacityTests {
        @Test
        @DisplayName("Enrolls students up to capacity")
        void enrollsUpToCapacity() {
            assertTrue(course.enrollStudent());
            assertTrue(course.enrollStudent());
            assertTrue(course.enrollStudent());
            assertEquals(3, course.getEnrolledStudents());
        }

        @Test
        @DisplayName("Rejects enrollment beyond capacity")
        void rejectsBeyondCapacity() {
            for (int i = 0; i < 3; i++) {
                course.enrollStudent();
            }
            assertFalse(course.enrollStudent());
        }

        @Test
        @DisplayName("Calculates available seats")
        void calculatesAvailableSeats() {
            course.enrollStudent();
            assertEquals(2, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Reports course not full initially")
        void reportsNotFullInitially() {
            assertFalse(course.isFull());
        }

        @Test
        @DisplayName("Reports course full at capacity")
        void reportsFullAtCapacity() {
            for (int i = 0; i < 3; i++) {
                course.enrollStudent();
            }
            assertTrue(course.isFull());
        }

        @Test
        @DisplayName("Returns zero available seats when full")
        void returnsZeroWhenFull() {
            for (int i = 0; i < 3; i++) {
                course.enrollStudent();
            }
            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Restores a seat after unenrollment")
        void restoresSeatAfterUnenrollment() {
            course.enrollStudent();
            course.unenrollStudent();
            assertEquals(3, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Uses thirty as default capacity")
        void usesDefaultCapacity() {
            Course defaultCourse = new Course("CS102", "Algorithms", 3, "Dr. Jones");
            assertEquals(30, defaultCourse.getMaxCapacity());
        }
    }

    @Nested
    @DisplayName("Waitlist Tests")
    class WaitlistTests {
        @BeforeEach
        void fillCourse() {
            for (int i = 0; i < 3; i++) {
                course.enrollStudent();
            }
        }

        @Test
        @DisplayName("Adds student when course is full")
        void addsWhenFull() {
            Student student = new Student("S1", "Ada", "ada@example.com");
            assertTrue(course.addToWaitlist(student));
        }

        @Test
        @DisplayName("Does not add student when course has space")
        void rejectsWhenNotFull() {
            Course available = new Course("CS103", "Databases", 3, "Dr. Lee", 2);
            assertFalse(available.addToWaitlist(new Student("S2", "Lin", "lin@example.com")));
        }

        @Test
        @DisplayName("Preserves waitlist FIFO order")
        void preservesFifoOrder() {
            Student first = new Student("S1", "Ada", "ada@example.com");
            Student second = new Student("S2", "Lin", "lin@example.com");
            course.addToWaitlist(first);
            course.addToWaitlist(second);
            assertEquals(first, course.getWaitlist().get(0));
            assertEquals(second, course.getWaitlist().get(1));
        }

        @Test
        @DisplayName("Moves a waitlisted student after unenrollment")
        void movesWaitlistedStudent() {
            Student student = new Student("S1", "Ada", "ada@example.com");
            course.addToWaitlist(student);
            course.unenrollStudent();
            assertTrue(course.promoteFromWaitlist());
            assertEquals(0, course.getWaitlist().size());
        }

        @Test
        @DisplayName("Removes first student during promotion")
        void removesFirstDuringPromotion() {
            Student first = new Student("S1", "Ada", "ada@example.com");
            Student second = new Student("S2", "Lin", "lin@example.com");
            course.addToWaitlist(first);
            course.addToWaitlist(second);
            course.unenrollStudent();
            course.promoteFromWaitlist();
            assertEquals(second, course.getWaitlist().get(0));
        }

        @Test
        @DisplayName("Rejects duplicate waitlist student")
        void rejectsDuplicate() {
            Student student = new Student("S1", "Ada", "ada@example.com");
            assertTrue(course.addToWaitlist(student));
            assertFalse(course.addToWaitlist(student));
        }

        @Test
        @DisplayName("Enforces waitlist capacity")
        void enforcesWaitlistCapacity() {
            for (int i = 0; i < 3; i++) {
                assertTrue(course.addToWaitlist(
                        new Student("S" + i, "Student " + i, "student" + i + "@example.com")));
            }
            assertFalse(course.addToWaitlist(
                    new Student("S4", "Over Limit", "over@example.com")));
        }
    }

    @Nested
    @DisplayName("Repeated Enrollment Tests")
    class RepeatedEnrollmentTests {
        @RepeatedTest(10)
        @DisplayName("Keeps state consistent during repeated enrollment")
        void repeatedEnrollment() {
            Course repeated = new Course("CS200", "Repeated", 3, "Dr. Smith", 10);
            for (int i = 0; i < 10; i++) {
                assertTrue(repeated.enrollStudent());
            }
            assertTrue(repeated.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Keeps count consistent across enrollment and drop cycles")
        void enrollmentDropCycles() {
            course.enrollStudent();
            course.unenrollStudent();
            assertEquals(0, course.getEnrolledStudents());
        }

        @RepeatedTest(10)
        @DisplayName("Never enrolls beyond capacity")
        void neverEnrollsBeyondCapacity() {
            for (int i = 0; i < 10; i++) {
                course.enrollStudent();
            }
            assertEquals(3, course.getEnrolledStudents());
        }

        @RepeatedTest(10)
        @DisplayName("Restores capacity after repeated drops")
        void restoresCapacity() {
            course.enrollStudent();
            course.unenrollStudent();
            assertEquals(3, course.getAvailableSeats());
        }

        @RepeatedTest(10)
        @DisplayName("Handles repeated waitlist operations")
        void waitlistOperations() {
            for (int i = 0; i < 3; i++) {
                course.enrollStudent();
            }
            Student student = new Student("S1", "Ada", "ada@example.com");
            assertTrue(course.addToWaitlist(student));
            assertEquals(1, course.getWaitlist().size());
        }
    }
}
