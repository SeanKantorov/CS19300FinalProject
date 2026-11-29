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
    private String note; //explains the name, why was I sick, why was I lazy etc etc

    public RestEntry(String name, String date, String note) {
        super(name, date);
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