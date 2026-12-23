/*
Создайте иерархию Employer: Developer, Teacher, Manager.

  1. В базовом классе разместите ФИО, зарплату,
     год трудоустройства и образование.
  2. Добавьте в наследники собственные параметры.
  3. Реализуйте getInfo(), calculateExperience()
     и calculateBonus().
  4. Реализуйте toString(), equals() и hashCode()
     в базовом классе.
  5. В производных классах переопределяйте эти методы
     только при необходимости учитывать дополнительные поля.
  6. Создайте экземпляры всех производных классов
     и продемонстрируйте полиморфный вызов общего метода.
  7. Если используется расчётная формула, выберите её
     самостоятельно и укажите в описании программы.
     Формулы расчёта бонуса: Developer: 15% от зарплаты,
     Teacher:20% от зарплаты, Manager:25% от зарплаты
 */

public class Main2 {
    public static void main(String[] args) {
        Employer emp = new Employer("Иванов", 80000, 2019, "Высшее");
        Developer dev = new Developer("Петров", 80000, 2021, "Высшее", "Java");
        Teacher tea = new Teacher("Сидорова", 70000, 2015, "Высшее", "Математика");
        Manager man = new Manager("Козлов", 100000, 2010, "Высшее", "Разработка");

        System.out.println(emp.getInfo() + ", стаж: " + emp.calculateExperience());
        System.out.println(dev.getInfo() + ", бонус: " + dev.calculateBonus());
        System.out.println(tea.getInfo() + ", бонус: " + tea.calculateBonus());
        System.out.println(man.getInfo() + ", бонус: " + man.calculateBonus());

        Employer copy = new Employer("Иванов", 90000, 2020, "Среднее");
        System.out.println(emp + " equals " + copy + ": " + emp.equals(copy));
        System.out.println("hashCode emp=" + emp.hashCode() + ", copy=" + copy.hashCode());
    }
}