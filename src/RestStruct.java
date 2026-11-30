/**
 * Fitness Tracker app
 * 
 * Inherits from struct and stores all the data associated with RestEntry
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 29, 2026
 */
public class RestStruct extends Struct {
    String note;
    public RestStruct(String name, String note) {
        super(name);
        this.note = note;
    }

    public String toString() {
        return "name: " + name + " note: " + note;
    }
}