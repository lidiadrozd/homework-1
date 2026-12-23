/*
 * Задание 4: массив Employer + полиморфизм
 * создаём массив родительского типа, кладём наследников
 * в цикле вызываем getInfo() и calculateBonus()
 * считаем общий фонд бонусов
 */

public class Main4 {
    public static void main(String[] args) {
        Employer[] staff = {
                new Developer("Иванов", 80000, 2019, "Высшее", "Java"),
                new Developer("Петров", 60000, 2021, "Высшее", "Python"),
                new Teacher("Сидорова", 70000, 2015, "Высшее", "Математика"),
                new Teacher("Козлова", 55000, 2018, "Высшее", "Физика"),
                new Manager("Новиков", 100000, 2010, "Высшее", "Разработка"),
                new Manager("Морозов", 120000, 2008, "Высшее", "Тестирование")
        };

        double total = 0;
        for (Employer e : staff) {
            System.out.println(e.getInfo() + ", бонус: " + e.calculateBonus());
            total += e.calculateBonus();
        }
        System.out.println("Общий фонд премий: " + total);
    }
}