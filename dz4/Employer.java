/*
 * Задание:

Создайте иерархию Employer: Developer, Teacher, Manager.
  1. В базовом классе разместите ФИО, зарплату,
     год трудоустройства и образование.
  2. Добавьте в наследники собственные параметры.
  3. Реализуйте getInfo(), calculateExperience()
     и calculateBonus().
  4. Реализуйте toString(), equals() и hashCode()
     в базовом классе.
   Базовый класс Employer
 * поля: ФИО, зарплата, год трудоустройства, образование
 * методы: getInfo, calculateExperience, calculateBonus
 * + toString, equals, hashCode
 */

import java.time.Year;
import java.util.Objects;

public class Employer {
    private String fio;
    private double salary;
    private int yearEmployed;
    private String education;

    public Employer(String fio, double salary, int yearEmployed, String education) {
        if (fio == null || fio.isBlank()) {
            throw new IllegalArgumentException("Укажите ФИО");
        }
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Некорректная зарплата");
        }
        int currentYear = Year.now().getValue();
        if (yearEmployed < 1 || yearEmployed > currentYear) {
            throw new IllegalArgumentException("Некорректный год трудоустройства");
        }
        this.fio = fio;
        this.salary = salary;
        this.yearEmployed = yearEmployed;
        this.education = education;
    }

    public String getFio() { return fio; }
    public double getSalary() { return salary; }
    public int getYearEmployed() { return yearEmployed; }
    public String getEducation() { return education; }

    public int calculateExperience() {
        return Year.now().getValue() - yearEmployed;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    public String getInfo() {
        return fio + ", з/п " + salary;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + fio + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employer employer = (Employer) o;
        return Objects.equals(fio, employer.fio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fio);
    }
}