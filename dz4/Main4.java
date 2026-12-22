/*
 * Задание 4: массив Employer + полиморфизм
 * создаём массив родительского типа, кладём наследников
 * в цикле вызываем getInfo() и calculateBonus()
 * считаем общий фонд бонусов
 */

public class Main4 {
    public static void main(String[] args) {
        Employer[] staff = {
                new Developer("Петров", 80000, 2019, "Высшее", "Java"),
                new Teacher("Сидорова", 45000, 2015, "Высшее", "Математика"),
                new Manager("Козлов", 70000, 2018, "Высшее", "Продажи"),
                new Developer("Иванов", 90000, 2020, "Высшее", "Python"),
                new Teacher("Волкова", 50000, 2017, "Высшее", "Физика"),
                new Manager("Соколов", 75000, 2016, "Высшее", "Логистика")
        };

        double totalBonus = 0;
        for (Employer e : staff) {
            System.out.println(e.getInfo());
            System.out.println(e);
            totalBonus += e.calculateBonus();
        }

        System.out.println("Общий фонд бонусов: " + totalBonus);
    }
}