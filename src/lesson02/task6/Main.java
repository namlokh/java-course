package lesson02.task6;

public class Main {
    public static void main(String[] args) {
        System.out.println("Минимум из 5, 2, 9, 1, 7: " + minOfFive(5, 2, 9, 1, 7));
        System.out.println("Минимум из 3.3, 4.4, 1.1, 2.2, 0.5: " + minOfFive(3.3, 4.4, 1.1, 2.2, 0.5));
    }

    static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e) {
        T min = a;
        if (b.compareTo(min) < 0) min = b;
        if (c.compareTo(min) < 0) min = c;
        if (d.compareTo(min) < 0) min = d;
        if (e.compareTo(min) < 0) min = e;
        return min;
    }
}
