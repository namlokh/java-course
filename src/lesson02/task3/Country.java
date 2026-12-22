package lesson02.task3;


import java.util.Scanner;

public class Country {
    private String name;
    private String continent;
    private int population;
    private String phoneCode;
    private String capital;
    private String cities;

    public void input(Scanner sc) {
        System.out.print("Название страны: ");
        name = sc.nextLine();
        System.out.print("Континент: ");
        continent = sc.nextLine();
        System.out.print("Количество жителей: ");
        population = sc.nextInt();
        sc.nextLine();
        System.out.print("Телефонный код: ");
        phoneCode = sc.nextLine();
        System.out.print("Столица: ");
        capital = sc.nextLine();
        System.out.print("Города: ");
        cities = sc.nextLine();
    }

    public void print() {
        System.out.println("Страна: " + name + ", " + continent + ", " + population + ", " + phoneCode + ", " + capital + ", " + cities);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContinent() { return continent; }
    public void setContinent(String continent) { this.continent = continent; }
    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }
    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }
    public String getCities() { return cities; }
    public void setCities(String cities) { this.cities = cities; }
}