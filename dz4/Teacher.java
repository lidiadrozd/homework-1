/*
 * Teacher - наследник Employer
 * доп поле: subject (предмет)
 * переопределяет calculateBonus и getInfo
 */

public class Teacher extends Employer {
    private String subject;

    public Teacher(String fio, double salary, int yearEmployed, String education, String subject) {
        super(fio, salary, yearEmployed, education);
        this.subject = subject;
    }

    public String getSubject() { return subject; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", предмет: " + subject;
    }
}