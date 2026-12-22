package lesson02.task8;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {4, 9, 1, 7, 3};
        System.out.println("Максимум в массиве: " + maxInArray(arr));
    }

    static <T extends Comparable<T>> T maxInArray(T[] arr) {
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) max = arr[i];
        }
        return max;
    }
}