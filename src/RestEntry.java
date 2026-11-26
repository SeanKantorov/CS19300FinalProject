import java.util.ArrayList;
/**
 * Fitness Tracker app
 * 
 * Rest entry subclass meant to handle days when I don't workout.
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */

public class RestEntry extends entry {
    private String note; //rest, sick, or to lazy?

    public RestEntry(String name, String date, ArrayList<Struct> activities, String note) {
        super(name, date, activities);
        this.note = note;
    }

    public void printActivities() {
        System.out.println(this.toString());
        super.printActivities();
    }

    public String toString() {
        return "Rest " + name + " " + date ;
    }
}