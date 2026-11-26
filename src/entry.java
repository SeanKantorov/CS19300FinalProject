import java.util.ArrayList;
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

public abstract class entry {
    protected String name;
    protected String date;
    protected ArrayList<Struct> activities; //format of the list is subject so change per subclass

    public entry(String name, String date, ArrayList<Struct> activities) {
        this.name = name;
        this.date = date;
        this.activities = activities;
        
    }

    public void addEntry(Struct struct, int index) {
        if (index < 0) {
            activities.add(struct);
            return;
        }
        activities.add(index, struct);
    }

    public void deleteEntry(int index) {
        if (index < 0) {
            activities.remove(activities.size() - 1);
            return;
        }
        activities.remove(index);
    }

    public void editEntry(Struct struct, int index) {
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
        for (Struct s : activities) {
            System.out.println(s.name + "Sets: " + s.sets + s.reps + "Weight" + s.weight);
        }
    }

    public abstract String toString();
}
