import java.util.ArrayList;
import java.io.Serializable;
/**
 * Fitness Tracker app
 * 
 * Entry base class, for a fitness tracker.
 * It is the most basic of methods, and data for each
 * entry that both workout and rest + future entries need.
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */

public abstract class entry implements Serializable {
    protected String name; //name of the entry, examples: push day, pull day, leg day, chest day, rest, sick, lazy, etc etc.
    protected String date;
    protected ArrayList<Struct> activities; //format of the list is subject so change per subclass

    public entry(String name, String date) {
        this.name = name;
        this.date = date;
        this.activities = new ArrayList<Struct>();
    }
    // get the string of the struct at the index
    public String getStructString(int index) {
        return activities.get(index).toString();
    }

    public int size() {
        return activities.size();
    }

    public void addStruct(Struct struct) {
        activities.add(struct);
    }

    public void addStruct(Struct struct, int index) {
        if (index < 0) {
            activities.add(struct);
            return;
        }
        activities.add(index, struct);
    }

    public void deleteStruct(int index) {
        activities.remove(index);
    }

    public void deleteStruct() {
        activities.remove(activities.size() - 1);
    }

    public void editStruct(Struct struct, int index) {
        activities.add(index, struct);
        activities.remove(index + 1);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Struct> getActivities() {
        return activities;
    }

    // subclasses should print it better considering turning this into a struct
    public void printActivities() {
        int index = 0;
        for (Struct s : activities) {
            System.out.println("Index " + (index) + ": " + s.name + " Sets: " + s.sets + " Reps: " + s.reps + " Weight: " + s.weight);
            index++;
        }
    }

    public abstract String toString();
}
