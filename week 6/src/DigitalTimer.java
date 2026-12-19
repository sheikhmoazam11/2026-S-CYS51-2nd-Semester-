public class DigitalTimer {
    private Counter hours;
    private Counter minutes;

    public DigitalTimer() {
        hours = new Counter(0, 23);
        minutes = new Counter(0, 59);
    }

    public DigitalTimer(int h, int m) {
        hours = new Counter(0, 23);
        minutes = new Counter(0, 59);
        set(h, m);
    }

    public String toString() {
        String h = "" + hours.get();
        String m = "" + minutes.get();
        if (h.length() == 1) h = "0" + h;
        if (m.length() == 1) m = "0" + m;
        return h + ":" + m;
    }

    public void tick() {
        minutes.tick();
        if (minutes.get() == 0) { // Agar minute 59 se 0 ho gaya to
            hours.tick(); // Ghanta barhao
        }
    }

    public void set(int h, int m) {
        if (h >= 0 && h <= 23 && m >= 0 && m <= 59) {
            hours.set(h);
            minutes.set(m);
        } else {
            System.out.println("Galat Time!");
        }
    }
}