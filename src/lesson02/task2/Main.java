package lesson02.task2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        City c = new City();
        c.input(sc);
        c.print();
    }
}
