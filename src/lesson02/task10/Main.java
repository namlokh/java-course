package lesson02.task10;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {4, 9, 1, 7, 3};
        sort(arr);
        System.out.println("Отсортированный массив: " + Arrays.toString(arr));
    }

    static <T extends Comparable<T>> void sort(T[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    T temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}