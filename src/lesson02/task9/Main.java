package lesson02.task9;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {4, 9, 1, 7, 3};
        System.out.println("Минимум в массиве: " + minInArray(arr));
    }

    static <T extends Comparable<T>> T minInArray(T[] arr) {
        T min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(min) < 0) min = arr[i];
        }
        return min;
    }
}