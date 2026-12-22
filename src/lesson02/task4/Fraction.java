package lesson02.task4;

import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator;

    public void input(Scanner sc) {
        System.out.print("Числитель: ");
        numerator = sc.nextInt();
        System.out.print("Знаменатель: ");
        denominator = sc.nextInt();
        if (denominator == 0) {
            System.out.println("Знаменатель не может быть 0, ставим 1");
            denominator = 1;
        }
    }

    public void print() {
        System.out.println(numerator + "/" + denominator);
    }

    public Fraction add(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator + other.numerator * this.denominator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction sub(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator - other.numerator * this.denominator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction mul(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.numerator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction div(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator;
        r.denominator = this.denominator * other.numerator;
        return r;
    }

    public int getNumerator() { return numerator; }
    public void setNumerator(int numerator) { this.numerator = numerator; }
    public int getDenominator() { return denominator; }
    public void setDenominator(int denominator) {
        if (denominator != 0) this.denominator = denominator;
    }
}