package lesson02.task1;

import java.util.Scanner;

public class Person {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;

    public void input(Scanner sc) {
        System.out.print("ФИО: ");
        fullName = sc.nextLine();
        System.out.print("Дата рождения: ");
        birthDate = sc.nextLine();
        System.out.print("Телефон: ");
        phone = sc.nextLine();
        System.out.print("Город: ");
        city = sc.nextLine();
        System.out.print("Страна: ");
        country = sc.nextLine();
        System.out.print("Адрес: ");
        address = sc.nextLine();
    }

    public void print() {
        System.out.println("Человек: " + fullName + ", " + birthDate + ", " + phone + ", " + city + ", " + country + ", " + address);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}