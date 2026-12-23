/*
Создайте класс Matrix с закрытым двумерным массивом double.

  1. В конструкторе принимайте количество строк и столбцов.
  2. Создавайте новый массив указанного размера.
  3. Добавьте метод записи значения в ячейку.
  4. Реализуйте получение количества элементов и вычисление суммы.
  5. Реализуйте умножение матрицы на число и прибавление
     числа ко всем элементам.
  6. Операции записи, умножения и прибавления должны
     изменять исходную матрицу.
  7. При недопустимых размерах или индексах генерируйте
     стандартное исключение Java. Например:
     throw new IllegalArgumentException("Недопустимый индекс");
  8. Создайте несколько объектов и продемонстрируйте
     работу каждого метода.
*/

public class Matrix {
    private final double[][] data;
    private final int rows;
    private final int cols;

    // Пункт 1 + 2: конструктор принимает размеры, создаёт массив
    // Пункт 7: при недопустимых размерах - IllegalArgumentException
    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Недопустимый размер: " + rows + "x" + cols);
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    // Пункт 4: количество элементов
    public int size() {
        return rows * cols;
    }

    // Пункт 3 + 7: запись значения в ячейку с проверкой индекса
    public void set(int r, int c, double v) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new IllegalArgumentException("Недопустимый индекс (" + r + "," + c + ")");
        }
        data[r][c] = v;
    }

    // Чтение значения с проверкой индекса
    public double get(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new IllegalArgumentException("Недопустимый индекс (" + r + "," + c + ")");
        }
        return data[r][c];
    }

    // Пункт 4: вычисление суммы
    public double sum() {
        double s = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                s += data[i][j];
        return s;
    }

    // Пункт 5 + 6: умножение на число, изменяет исходную матрицу
    public void multiplyBy(double k) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] *= k;
    }

    // Пункт 5 + 6: прибавление числа ко всем элементам
    public void addToEach(double v) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] += v;
    }

    // Печать матрицы построчно
    public void print() {
        for (int i = 0; i < rows; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < cols; j++) {
                if (j > 0) sb.append(" ");
                sb.append(data[i][j]);
            }
            System.out.println(sb);
        }
    }

    // Пункт 8: демонстрация работы каждого метода
    public static void main(String[] args) {
        System.out.println("=== Создание матрицы 2x3 ===");
        Matrix m = new Matrix(2, 3);

        System.out.println("=== Запись значений (set) ===");
        m.set(0, 0, 1); m.set(0, 1, 2); m.set(0, 2, 3);
        m.set(1, 0, 4); m.set(1, 1, 5); m.set(1, 2, 6);
        m.print();

        System.out.println("Размер (size): " + m.size());
        System.out.println("Сумма (sum): " + m.sum());

        System.out.println("=== Умножение на 2 (multiplyBy) ===");
        m.multiplyBy(2);
        m.print();
        System.out.println("Сумма после умножения: " + m.sum());

        System.out.println("=== Прибавление 10 (addToEach) ===");
        m.addToEach(10);
        m.print();
        System.out.println("Сумма после прибавления: " + m.sum());

        System.out.println("=== Проверка исключений ===");
        try {
            new Matrix(0, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано: " + e.getMessage());
        }
        try {
            m.set(-1, 0, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано: " + e.getMessage());
        }
    }
}