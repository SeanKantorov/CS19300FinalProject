import java.io.Serializable;
/**
 * Fitness Tracker app
 * 
 * A Struct that organizes all data needed
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */
public class Struct implements Serializable {
    public String name; //name of the activity, examples: bench press, incline bench press, pushups, pullups, squats, etc etc.
    public float sets;
    public float reps;
    public float weight;

    // if this is for a rest class then all the float values should be set to 0;
    public Struct(String name, float sets, float reps, float weight) {
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String toString() {
        return "name: " + name + ", sets: " + sets + ", reps: " + reps + ", weight: " + weight;
    }
}