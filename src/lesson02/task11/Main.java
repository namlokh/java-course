package lesson02.task11;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] arr = {4, 9, 1, 7, 3};
        sort(arr);
        System.out.println("Отсортированный массив: " + Arrays.toString(arr));
        System.out.println("Индекс числа 7: " + binarySearch(arr, 7));
        System.out.println("Индекс числа 100: " + binarySearch(arr, 100));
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

    static <T extends Comparable<T>> int binarySearch(T[] arr, T target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = arr[mid].compareTo(target);
            if (cmp == 0) return mid;
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
