public class DayType {
    String day;

    DayType(String d) {
        day = d;
    }

    void setDay(String d) {
        day = d;
    }

    
    void printDay() {
        System.out.println(day);
    }

    String returnDay() {
        return day;
    }

    String nextDay() {
        if (day.equals("Mon")) return "Tue";
        if (day.equals("Tue")) return "Wed";
        if (day.equals("Wed")) return "Thu";
        if (day.equals("Thu")) return "Fri";
        if (day.equals("Fri")) return "Sat";
        if (day.equals("Sat")) return "Sun";
        if (day.equals("Sun")) return "Mon";
        return day;
    }

    String prevDay() {
        if (day.equals("Mon")) return "Sun";
        if (day.equals("Tue")) return "Mon";
        if (day.equals("Wed")) return "Tue";
        if (day.equals("Thu")) return "Wed";
        if (day.equals("Fri")) return "Thu";
        if (day.equals("Sat")) return "Fri";
        if (day.equals("Sun")) return "Sat";
        return day;
    }

    String addDays(int n) {
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int index = 0;
        for (int i = 0; i < 7; i++) {
            if (days[i].equals(day)) index = i;
        }
        int newIndex = (index + n) % 7;
        return days[newIndex];
    }

    public static void main(String[] args) {
        DayType d = new DayType("Mon");
        d.printDay(); // Mon
        System.out.println("Next: " + d.nextDay()); // Tue
        System.out.println("Prev: " + d.prevDay()); // Sun
        System.out.println("Mon + 4 = " + d.addDays(4)); // Fri
        System.out.println("Tue + 13 = " + new DayType("Tue").addDays(13)); // Mon
    }
}