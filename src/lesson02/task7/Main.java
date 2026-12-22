package lesson02.task7;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5};
        System.out.println("Среднее: " + average(arr));

        Double[] arr2 = {1.5, 2.5, 3.5};
        System.out.println("Среднее: " + average(arr2));
    }

    static <T extends Number> double average(T[] arr) {
        double sum = 0;
        for (T x : arr) sum += x.doubleValue();
        return sum / arr.length;
    }
}