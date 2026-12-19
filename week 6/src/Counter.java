public class Counter {
    int value;
    int min;
    int max;

    Counter(int min, int max) {
        this.min = min;
        this.max = max;
        this.value = min;
    }

    void set(int v) {
        if (v >= min && v <= max) value = v;
    }

    int get() {
        return value;
    }

    void tick() {
        value = value + 1;
        if (value > max) value = min;
    }

    public String toString() {
        return "" + value;
    }
}