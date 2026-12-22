package lesson02.task4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction f1 = new Fraction();
        Fraction f2 = new Fraction();

        System.out.println("Первая дробь:");
        f1.input(sc);
        System.out.println("Вторая дробь:");
        f2.input(sc);

        System.out.print("f1 = "); f1.print();
        System.out.print("f2 = "); f2.print();

        System.out.print("Сложение: "); f1.add(f2).print();
        System.out.print("Вычитание: "); f1.sub(f2).print();
        System.out.print("Умножение: "); f1.mul(f2).print();
        System.out.print("Деление: "); f1.div(f2).print();
    }
}
