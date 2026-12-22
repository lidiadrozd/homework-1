/*
 * Manager - наследник Employer
 * доп поле: department (отдел)
 * переопределяет calculateBonus и getInfo
 */

public class Manager extends Employer {
    private String department;

    public Manager(String fio, double salary, int year, String edu, String department) {
        super(fio, salary, year, edu);
        this.department = department;
    }

    // бонус 25%
    @Override
    public double calculateBonus() {
        return getSalary() * 0.25;
    }

    @Override
    public String getInfo() {
        return "Менеджер: " + getFio() + ", отдел: " + department;
    }
}