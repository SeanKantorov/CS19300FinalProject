import java.io.Serializable;
/**
 * Fitness Tracker app
 * 
 * A Struct base class that holds data needed for entry
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 29, 2026
 */
public abstract class Struct implements Serializable {
    public String name; //name of the activity, examples: bench press, incline bench press, pushups, pullups, squats, rest day etc etc.

    // if this is for a rest class then all the float values should be set to 0;
    public Struct(String name) {
        this.name = name;
    }

    public abstract String toString();
}