import java.util.ArrayList;
/**
 * Fitness Tracker app
 * 
 * Workout entry subclass meant to handle days when I workout
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */

public class WorkoutEntry extends entry {
    public WorkoutEntry(String name, String date) {
        super(name, date);
    }

    public void printActivities() {
        System.out.println("Workout " + name + " " + date);
        super.printActivities();
    }

    public String toString() {
        String returning = "Workout " + name + " " + date;
        for (Struct activity : activities) {
            returning += "\n" + activity.toString();
        }
        return returning;
    }
}