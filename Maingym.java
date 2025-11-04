public class Maingym {
    public static void main(String[] args) {
        gymmember m1 = new gymmember("Andrew", 25, 3, 7100);
        gymmember m2 = new gymmember("Mary", 28);


        m1.showInfo();
        m2.showInfo();

        gymmember.showTotalStats();


        m2.addworkouts(5,11900);
        m2.addworkouts(1,950);

        m2.showInfo();
        gymmember.showTotalStats();

        m1.resetprogress();
        m1.showInfo();
        gymmember.showTotalStats();


    }
}
