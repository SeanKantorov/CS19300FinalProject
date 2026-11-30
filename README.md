# CS19300 Final Workout Tracker

A workout tacker that runs everyday that can store and read workout data.

## The Problem

During high-school I attended a weight lifting class which taught me how to properly lift weights and build healthy habits. However after coming to Purdue I stopped working out, and have developed some unhealthier habits.

## How It Works
By running `java Main input` The user will be prompted to enter their workout/rest day activities into a single entry. All the activities are stored as subclasses of the Struct class. The respective entry class stores the struct which is then written into a file based off the current year. If the user wishes to view the previously stored data they can run `java Main output` and view the workout data for either a current year, or previously specified year. 

![System diagram](docs/systemDiagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** io, util, time
- **External tools:** cron

## Setup

java jdk is installed, preferably 25.0+

```bash
git clone https://github.com/SeanKantorov/CS19300FinalProject
```

## Usage
```bash
cd CS19300FinalProject/src
javac *.java
```
To enter a workout use `java Main input`, user input shown with brackets:
```bash
Today is 2026-11-30
Enter w for workout, r for rest:
[w]
Enter name:
[leg day]
Enter activity name, sets, reps, weight (or type "done" to finish):
[squats, 4, 5, 315]
Enter activity name, sets, reps, weight (or type "done" to finish):
[deadlifts, 6, 7, 225]
Enter activity name, sets, reps, weight (or type "done" to finish):
[done]
Workout leg day 2026-11-30
Index 0: name: squats, sets: 4.0, reps: 5.0, weight: 315.0
Index 1: name: deadlifts, sets: 6.0, reps: 7.0, weight: 225.0
Writing 0 old entries to file
Writing new entry to file
```

To see previous workouts use `java Main output`, user input shown with brackets:

```bash
Today is 2026-11-30
What year would you like to view the data from? hit enter for current year
2026
Printing 1 old entries
Workout leg day 2026-11-30
Index 0: name: squats, sets: 4.0, reps: 5.0, weight: 315.0
Index 1: name: deadlifts, sets: 6.0, reps: 7.0, weight: 225.0
```


## Roadmap

Features you haven't built yet but plan to (pull these from your
"Schedule" quadrant in the Eisenhower Matrix). 
- [x] MVP (adding input output + file reading + date tracking)
- [x] Adding file organization system to handle long term storage
- [ ] Desktop/mobile notifications
- [ ] Visual interface
- [ ] Calorie Calculator
- [ ] Data Analysis

## Author

Sean Kantorov, [github](https://github.com/SeanKantorov)