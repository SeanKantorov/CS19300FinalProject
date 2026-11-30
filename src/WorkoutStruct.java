/**
 * Fitness Tracker app
 * 
 * Inherits from struct and stores all the data associated with WorkoutEntry
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 29, 2026
 */
public class WorkoutStruct extends Struct {
    public String name; //name of the activity, examples: bench press, incline bench press, pushups, pullups, squats, etc etc.
    public float sets;
    public float reps;
    public float weight;

    public WorkoutStruct(String name, float sets, float reps, float weight) {
        super(name);
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String toString() {
        return "name: " + super.name + ", sets: " + sets + ", reps: " + reps + ", weight: " + weight;
    }
}