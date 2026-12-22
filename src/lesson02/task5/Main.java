package lesson02.task5;

public class Main {
    public static void main(String[] args) {
        System.out.println("Максимум из 3, 7, 5: " + maxOfThree(3, 7, 5));
        System.out.println("Максимум из 2.5, 1.1, 9.9: " + maxOfThree(2.5, 1.1, 9.9));
    }

    static <T extends Comparable<T>> T maxOfThree(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) max = b;
        if (c.compareTo(max) > 0) max = c;
        return max;
    }
}