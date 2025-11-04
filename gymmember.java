public class gymmember {
    String name;
    int age;
    int workouts;
    double caloriesBurned;


    static int totalmembers = 0;
    static double totalcaloriesall = 0;

    public gymmember(String name, int age, int workouts, double caloriesBurned) {
        this.name = name;
        this.age = age;
        this.workouts = workouts;
        this.caloriesBurned = caloriesBurned;
        totalmembers++;
        totalcaloriesall += caloriesBurned;
    }
    public gymmember(String name, int age) {
        this(name , age , 0 , 0);
    }
    public gymmember(){
        this("unknown", 0 , 0 , 0);
    }
    void addworkouts(int count, double calories) {
        workouts += count;
        caloriesBurned += calories;
        totalcaloriesall += calories;
        System.out.println(name + " completed " + count + " workouts and burned " + calories + " calories!");
    }
    double averagecaloriesburned() {
        if (workouts == 0){
            return 0;
        }
        return caloriesBurned / workouts;
    }
    void resetprogress(){
        totalcaloriesall -= caloriesBurned;
        workouts = 0;
        caloriesBurned = 0;
        System.out.println(name + "'s progress has been reset.");
    }
    void showInfo() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Workouts : " + workouts);
        System.out.println("Calories burned : " + caloriesBurned);
        System.out.println("Average calories per workout : " + averagecaloriesburned());
        System.out.println("----------------------");
    }
    static void showTotalStats(){
        System.out.println("Total gym members : " + totalmembers);
        System.out.println("Total calories per workout : " + totalcaloriesall);
        System.out.println("======================");

    }

}
