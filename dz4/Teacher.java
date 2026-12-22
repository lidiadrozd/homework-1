/*
 * Teacher - наследник Employer
 * доп поле: subject (предмет)
 * переопределяет calculateBonus и getInfo
 */

public class Teacher extends Employer {
    private String subject;

    public Teacher(String fio, double salary, int year, String edu, String subject) {
        super(fio, salary, year, edu);
        this.subject = subject;
    }

    // бонус 20%
    @Override
    public double calculateBonus() {
        return getSalary() * 0.2;
    }

    @Override
    public String getInfo() {
        return "Преподаватель: " + getFio() + ", предмет: " + subject;
    }
}