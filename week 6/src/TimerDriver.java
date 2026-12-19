public class TimerDriver {
    public static void main(String[] args) {
        DigitalTimer t1 = new DigitalTimer();
        System.out.println("Start: " + t1);

        t1.set(23, 58);
        System.out.println("Set: " + t1);

        t1.tick();
        System.out.println("After Tick: " + t1);

        t1.tick();
        System.out.println("After Tick: " + t1); // 00:00 ho jayega

        DigitalTimer t2 = new DigitalTimer(10, 30);
        System.out.println("T2: " + t2);
    }
}