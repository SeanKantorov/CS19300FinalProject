import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.EOFException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Fitness Tracker app
 * 
 * Main handles the input and output of the program, and is the entry point for the program.
 *
 * @author Sean Kantorov Fall 2026 CS 19300
 * @version Nov 29, 2026
 */
public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        String date = today.toString(); //the format of the date is yyyy-mm-dd
        String filePath = "../out/entries" + date.substring(0,4) + ".dat";
        System.out.println("Today is " + date);
        entry cEntry;
        //the cron job that this is tied to should pass in the argument of input
        //this handles entering new data into the file
        try (BufferedReader inp = new BufferedReader(new InputStreamReader(System.in))) {
            if (args.length > 0 && args[0].equals("input")) {
                
                    //getting the input to later store in a file for safe keeping
                    System.out.println("Enter w for workout, r for rest:");
                    String wr = inp.readLine();
                    System.out.println("Enter name: "); 
                    String name = inp.readLine();
                    //input for a workout entry
                    if (wr.equals("w")) {
                        cEntry = new WorkoutEntry(name, date);
                        while (true) {
                            System.out.println("Enter activity name, sets, reps, weight (or type \"done\" to finish): ");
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
                            WorkoutStruct activity = new WorkoutStruct(activityName, sets, reps, weight);
                            cEntry.addStruct(activity);
                        }
                        cEntry.printActivities();
                        //here or earlier I would add the ability to edit the entry, but is not necessary in the MVP
                    } else if (wr.equals("r")) {
                        System.out.println("Enter note: ");
                        String note = inp.readLine();
                        cEntry = new RestEntry(name, date);
                        cEntry.addStruct(new RestStruct(name, note));
                        cEntry.printActivities();
                    } else {
                        System.out.println("Invalid input, enter w for workout, r for rest"); //the check is here because I don't want to check twice
                        return;
                    }
                    //entering the entry into the file here
                    //I add all the old entries to a list, then write them all back to the file then add the new entry as there is no easy way to append using ObjectOutputStream
                    ArrayList<entry> entries = new ArrayList<entry>();
                    ObjectInputStream ois = null;
                    try {
                        ois = new ObjectInputStream(new FileInputStream(filePath));
                        while (true) {
                            try {
                                entries.add((entry) ois.readObject());
                            } catch (ClassNotFoundException e) {
                                e.printStackTrace();
                                break;
                            }
                        }
                    } catch (EOFException e) {
                        if (ois != null) {
                        ois.close();
                        }
                    } catch (IOException e) {}
                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
                        System.out.println("Writing " + entries.size() + " old entries to file");
                        for (entry en : entries) {
                            oos.writeObject(en);
                        }
                        System.out.println("Writing new entry to file");
                        oos.writeObject(cEntry); // write the new entry to the file
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                
            //this handles viewing past output
            } else if (args.length > 0 && args[0].equals("output")) {
                //output the entries from the file
                System.out.println("What year would you like to view the data from? hit enter for current year");
                String year = inp.readLine();
                if (!(year == null || year.equals(""))) {
                    filePath = "../out/entries" + year.trim() + ".dat";
                }
                ArrayList<entry> entries = new ArrayList<entry>();
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
                    while (true) {
                        try {
                            entries.add((entry) ois.readObject());
                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                            break;
                        } catch (EOFException e) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("Printing " + entries.size() + " old entries");
                for (entry en : entries) {
                    en.printActivities();
                }
            } else {
                System.out.println("Invalid input, enter 'input' to input an entry or 'output' to output all entries");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}