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
    public WorkoutEntry(String name, String date, ArrayList<Struct> activities) {
        super(name, date, activities);
    }

    public void printActivities() {
        System.out.println(this.toString());
        super.printActivities();
    }

    public String toString() {
        return "Workout " + name + " " + date;
    }
}