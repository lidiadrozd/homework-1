/*
 * демонстрация задания 2
 * создаём объекты всех типов и вызываем методы
 */

public class Main2 {
    public static void main(String[] args) {
        Employer emp = new Employer("Иванов", 50000, 2020, "Высшее");
        Developer dev = new Developer("Петров", 80000, 2019, "Высшее", "Java");
        Teacher tea = new Teacher("Сидорова", 45000, 2015, "Высшее", "Математика");
        Manager man = new Manager("Козлов", 70000, 2018, "Высшее", "Продажи");

        System.out.println(emp.getInfo());
        System.out.println(dev.getInfo());
        System.out.println(tea.getInfo());
        System.out.println(man.getInfo());
        System.out.println("Бонус dev: " + dev.calculateBonus());
        System.out.println(emp);
        System.out.println("equals: " + emp.equals(dev));
    }
}