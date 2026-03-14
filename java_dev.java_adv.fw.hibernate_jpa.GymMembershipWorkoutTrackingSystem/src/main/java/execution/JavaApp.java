package execution;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import entity.Member;
import entity.Workout;

public class JavaApp {

    public static void execution() {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("gym-unit");

        EntityManager em = emf.createEntityManager();

        // Add Member with Workout
        String name = sc.next();
        String membership = sc.next();
        String exercise = sc.next();
        int duration = sc.nextInt();
        String date = sc.next();

        if (duration <= 0) {
            System.out.println("Invalid duration");
            return;
        }

        LocalDate workoutDate = LocalDate.parse(date);

        em.getTransaction().begin();

        Member member = new Member();
        member.setName(name);
        member.setMembershipType(membership);
        member.setWorkouts(new ArrayList<>());

        Workout workout = new Workout();
        workout.setExerciseName(exercise);
        workout.setDuration(duration);
        workout.setWorkoutDate(workoutDate);
        workout.setMember(member);

        member.getWorkouts().add(workout);

        em.persist(member);

        em.getTransaction().commit();

        System.out.println("Member added successfully");
        System.out.println("ID: " + member.getId());
        System.out.println("Name: " + member.getName());
        System.out.println("Membership: " + member.getMembershipType());
        System.out.println("Workouts:");

        for (Workout w : member.getWorkouts()) {
            System.out.println("  Exercise: " + w.getExerciseName());
            System.out.println("  Duration: " + w.getDuration());
            System.out.println("  Date: " + w.getWorkoutDate());
        }
        // Search Member
        int id = sc.nextInt();

        Member m = em.createQuery(
                "SELECT m FROM Member m WHERE m.id = :id", Member.class)
                .setParameter("id", id)
                .getSingleResult();

        System.out.println("ID: " + m.getId());
        System.out.println("Name: " + m.getName());
        System.out.println("Membership: " + m.getMembershipType());
        System.out.println("Workouts:");

        for (Workout w1 : m.getWorkouts()) {
            System.out.println("  Exercise: " + w1.getExerciseName());
            System.out.println("  Duration: " + w1.getDuration());
            System.out.println("  Date: " + w1.getWorkoutDate());
        }

        // Update Workout Duration
        int memberId = sc.nextInt();
        int workoutId = sc.nextInt();
        int newDuration = sc.nextInt();

        em.getTransaction().begin();

        Member updateMember = em.find(Member.class, memberId);

        if(updateMember != null){
            for (Workout w1 : updateMember.getWorkouts()) {
                if (w1.getId() == workoutId) {
                    w1.setDuration(newDuration);
                }
            }

            em.merge(updateMember);
        }

        em.getTransaction().commit();

        System.out.println("Workout updated successfully");

        // Delete Member
        int deleteId = sc.nextInt();

        em.getTransaction().begin();

        Member del = em.find(Member.class, deleteId);

        if(del != null){
            em.remove(del);
        }

        em.getTransaction().commit();

        System.out.println("Member deleted successfully");

        em.close();
        emf.close();
    }
}