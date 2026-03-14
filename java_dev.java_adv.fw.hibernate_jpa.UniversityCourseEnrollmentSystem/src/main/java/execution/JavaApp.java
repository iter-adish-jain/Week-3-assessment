package execution;

import java.time.LocalDate;
import java.util.*;

import jakarta.persistence.*;
import entity.Course;
import entity.Enrollment;

public class JavaApp {

    public static void execution() {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("university-unit");

        EntityManager em = emf.createEntityManager();

        // Add Course with Enrollment
        String courseName = sc.next();
        String instructor = sc.next();
        String studentName = sc.next();
        String date = sc.next();

        LocalDate enrollmentDate = LocalDate.parse(date);

        em.getTransaction().begin();

        Course course = new Course();
        course.setCourseName(courseName);
        course.setInstructor(instructor);

        Enrollment enrollment = new Enrollment();
        enrollment.setStudentName(studentName);
        enrollment.setEnrollmentDate(enrollmentDate);
        enrollment.setCourse(course);

        List<Enrollment> list = new ArrayList<>();
        list.add(enrollment);

        course.setEnrollments(list);

        em.persist(course);

        em.getTransaction().commit();

        System.out.println("Course added successfully");
        System.out.println("ID: " + course.getId());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Instructor: " + course.getInstructor());
        System.out.println("Enrollments:");

        for (Enrollment enrollment1 : course.getEnrollments()) {
            System.out.println("  Student Name: " + enrollment1.getStudentName());
            System.out.println("  Enrollment Date: " + enrollment1.getEnrollmentDate());
        }
        // Search Course
        int id = sc.nextInt();

        Course c = em.find(Course.class, id);

        if (c != null) {

            System.out.println("ID: " + c.getId());
            System.out.println("Course: " + c.getCourseName());
            System.out.println("Instructor: " + c.getInstructor());

            System.out.println("Enrollments:");

            for (Enrollment e : c.getEnrollments()) {
                System.out.println("  Student Name: " + e.getStudentName());
                System.out.println("  Enrollment Date: " + e.getEnrollmentDate());
            }
        }

        // Update Enrollment Date
        int courseId = sc.nextInt();
        int enrollmentId = sc.nextInt();
        String newDate = sc.next();

        em.getTransaction().begin();

        Enrollment e = em.find(Enrollment.class, enrollmentId);

        if (e != null) {
            e.setEnrollmentDate(LocalDate.parse(newDate));
            em.merge(e);
            System.out.println("Enrollment updated successfully");
        }

        em.getTransaction().commit();

        // Delete Course
        int deleteId = sc.nextInt();

        em.getTransaction().begin();

        Course deleteCourse = em.find(Course.class, deleteId);

        if (deleteCourse != null) {
            em.remove(deleteCourse);
            System.out.println("Course deleted successfully");
        }

        em.getTransaction().commit();

        em.close();
        emf.close();
        
       sc.close();
    }
}