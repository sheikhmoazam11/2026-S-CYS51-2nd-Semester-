public class JTime {
    int hour, minute, second;

    public JTime() {
        hour = 0; minute = 0; second = 0;
    }

    public JTime(int h, int m, int s) {
        hour = h; minute = m; second = s;
    }

    public JTime(JTime t) {
        hour = t.hour; minute = t.minute; second = t.second;
    }

    public JTime(int total) {
        hour = total / 3600;
        minute = (total % 3600) / 60;
        second = total % 60;
    }

    int toSeconds() {
        return hour * 3600 + minute * 60 + second;
    }

    int elapsedInSeconds(JTime other) {
        return toSeconds() - other.toSeconds();
    }

    JTime elapsedAsTimeStamp(JTime other) {
        return new JTime(elapsedInSeconds(other));
    }

    void show() {
        System.out.println(hour + ":" + minute + ":" + second);
    }

    public static void main(String[] args) {
        JTime t1 = new JTime(10, 30, 0);
        JTime t2 = new JTime(12, 30, 0);
        System.out.println("Seconds: " + t1.elapsedInSeconds(t2));
        t1.elapsedAsTimeStamp(t2).show();
    }
}