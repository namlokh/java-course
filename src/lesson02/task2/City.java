package lesson02.task2;

import java.util.Scanner;

public class City {
    private String name;
    private String region;
    private String country;
    private int population;
    private String postalCode;
    private String phoneCode;

    public void input(Scanner sc) {
        System.out.print("Название города: ");
        name = sc.nextLine();
        System.out.print("Название региона: ");
        region = sc.nextLine();
        System.out.print("Название страны: ");
        country = sc.nextLine();
        System.out.print("Количество жителей: ");
        population = sc.nextInt();
        sc.nextLine();
        System.out.print("Почтовый индекс: ");
        postalCode = sc.nextLine();
        System.out.print("Телефонный код: ");
        phoneCode = sc.nextLine();
    }

    public void print() {
        System.out.println("Город: " + name + ", " + region + ", " + country + ", " + population + ", " + postalCode + ", " + phoneCode);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
}