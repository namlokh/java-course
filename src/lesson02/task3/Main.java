package lesson02.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Country country = new Country();
        country.input(sc);
        country.print();
    }
}