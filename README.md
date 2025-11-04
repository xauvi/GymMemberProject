# GymMemberProject

A Java project to manage gym members.  
Demonstrates core **OOP concepts**: classes, objects, constructors, methods, overloading, and `static` fields and methods.

---

## Features

- Create gym members using different constructors:
  - Full constructor with name, age, number of workouts, and calories burned.
  - Constructor with only name and age (workouts and calories start at 0).
  - No-argument constructor (default values).
- Add workouts and track calories burned.
- Calculate average calories per workout.
- Reset a member's progress.
- Display individual member information.
- **Static fields and methods** for overall statistics:
  - Total number of members.
  - Total calories burned by all members.

---

## Classes

### GymMember
- Fields:
  - `name` — member's name
  - `age` — member's age
  - `workouts` — number of workouts
  - `caloriesBurned` — calories burned
  - `static totalMembers` — total number of gym members
  - `static totalCaloriesAll` — total calories burned by all members
- Methods:
  - `addWorkouts(int count, double calories)` — add a workout
  - `averageCaloriesBurned()` — calculate average calories per workout
  - `resetProgress()` — reset progress
  - `showInfo()` — display member information
  - `static showTotalStats()` — display overall statistics

### MainGym
- Contains the `main()` method to demonstrate the GymMember class.

---

## Example Output

```text
Name : Andrew
Age : 25
Workouts : 3
Calories burned : 7100.0
Average calories per workout : 2366.67
----------------------
Name : Mary
Age : 28
Workouts : 0
Calories burned : 0.0
Average calories per workout : 0.0
----------------------
Total gym members : 2
Total calories burned : 7100.0
======================
Mary completed 5 workouts and burned 11900.0 calories!
Mary completed 1 workouts and burned 950.0 calories!
Name : Mary
Age : 28
Workouts : 6
Calories burned : 12850.0
Average calories per workout : 2141.67
----------------------
Total gym members : 2
Total calories burned : 19950.0
======================
Andrew's progress has been reset.
Name : Andrew
Age : 25
Workouts : 0
Calories burned : 0.0
Average calories per workout : 0.0
----------------------
Total gym members : 2
Total calories burned : 12850.0
======================
