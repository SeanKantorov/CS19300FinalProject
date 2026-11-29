import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.time.LocalDate;
/**
 * Fitness Tracker app
 * 
 * Main handles the input and output of the program, and is the entry point for the program.
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 26, 2026
 */
public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        String date = today.toString(); //the format of the date is yyyy-mm-dd
        System.out.println("Today is " + date);
        entry entry;
        // add multi line comment about how cron job should use this and the user can also access it
        if (args.length > 0 && args[0].equals("input")) {
            try (BufferedReader inp = new BufferedReader(new InputStreamReader(System.in))) {
                // getting the input to later store in a file for safe keeping
                System.out.println("enter w for workout, r for rest:");
                String wr = inp.readLine();
                System.out.println("Enter workout name: "); 
                String name = inp.readLine();
                // input for a workout entry
                if (wr.equals("w")) {
                    entry = new WorkoutEntry(name, date);
                    while (true) {
                        System.out.println("Enter activity name, sets, reps, weight (or type 'done' to finish): ");
                        String line = inp.readLine();
                        if (line.equals("done")) {
                            break;
                        }
                        String[] parts = line.split(",");
                        if (parts.length != 4) {
                            System.out.println("Invalid input. Please enter activity name, sets, reps, weight separated by commas.");
                            continue;
                        }
                        String activityName = parts[0].trim();
                        float sets = Float.parseFloat(parts[1].trim());
                        float reps = Float.parseFloat(parts[2].trim());
                        float weight = Float.parseFloat(parts[3].trim());
                        Struct activity = new Struct(activityName, sets, reps, weight);
                        entry.addStruct(activity); // add to the end of the list
                    }
                    entry.printActivities();
                    // here or earlier I would add the ability to edit the entry, but is not necessary in the MVP
                } else if (wr.equals("r")) {
                    System.out.println("Enter note: ");
                    String note = inp.readLine();
                    entry = new RestEntry(name, date, note);
                } else {
                    System.out.println("Invalid input, enter w for workout, r for rest"); //the check is here because I don't want to check twice
                    return;
                }
                // entering the entry into the file here
            } catch (IOException e) { }   
        }
    }
}