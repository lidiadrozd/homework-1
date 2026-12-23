/*
 * Manager - наследник Employer
 * доп поле: department (отдел)
 * переопределяет calculateBonus и getInfo
 */

public class Manager extends Employer {
    private String department;

    public Manager(String fio, double salary, int yearEmployed, String education, String department) {
        super(fio, salary, yearEmployed, education);
        this.department = department;
    }

    public String getDepartment() { return department; }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.25;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + ", отдел: " + department;
    }
}