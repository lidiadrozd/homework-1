/*
 * Задание 2: базовый класс Employer
 * поля: ФИО, зарплата, год трудоустройства, образование
 * методы: getInfo, calculateExperience, calculateBonus
 * + toString, equals, hashCode
 */

public class Employer {
    private String fio;  // закрытые поля
    private double salary;
    private int yearEmployed;
    private String education;

    public Employer(String fio, double salary, int yearEmployed, String education) {
        this.fio = fio;
        this.salary = salary;
        this.yearEmployed = yearEmployed;
        this.education = education;
    }

    // геттеры
    public String getFio() { return fio; }
    public double getSalary() { return salary; }

    // стаж
    public int calculateExperience() {
        return 2026 - yearEmployed;
    }

    // бонус 10%
    public double calculateBonus() {
        return salary * 0.1;
    }

    public String getInfo() {
        return "ФИО: " + fio + ", з/п: " + salary;
    }

    @Override
    public String toString() {
        return "Employer{" + fio + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employer)) return false;
        Employer e = (Employer) o;
        return fio.equals(e.fio);
    }

    @Override
    public int hashCode() {
        return fio.hashCode();
    }
}