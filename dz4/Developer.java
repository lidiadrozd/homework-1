/*
 * Developer - наследник Employer
 * доп поле: language (язык программирования)
 * переопределяет calculateBonus и getInfo
 */

public class Developer extends Employer {
    private String language;

    public Developer(String fio, double salary, int yearEmployed, String education, String language) {
        super(fio, salary, yearEmployed, education);
        this.language = language;
    }

    public String getLanguage() { return language; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", язык: " + language;
    }
}