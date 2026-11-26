/**
 * Fitness Tracker app
 * 
 * A Struct that organizes all data needed
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */
public class Struct {
    public String name;
    public float sets;
    public float reps;
    public float weight;

    public Struct(String name, float sets, float reps, float weight) {
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }
}