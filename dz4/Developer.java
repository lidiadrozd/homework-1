/*
 * Developer - наследник Employer
 * доп поле: language (язык программирования)
 * переопределяет calculateBonus и getInfo
 */

public class Developer extends Employer {
    private String language;

    public Developer(String fio, double salary, int year, String edu, String language) {
        super(fio, salary, year, edu);  // вызов конструктора родителя
        this.language = language;
    }

    // бонус 15% для разрабов
    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }

    @Override
    public String getInfo() {
        return "Разработчик: " + getFio() + ", язык: " + language;
    }
}