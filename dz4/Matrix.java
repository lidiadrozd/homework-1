/*
 * Задание 1: класс Matrix с закрытым двумерным массивом double.
 * - конструктор принимает строки и столбцы
 * - методы: set, get, size, sum, multiplyBy, addToAll
 * - операции меняют исходную матрицу
 * - при ошибках кидаем IllegalArgumentException
 */

public class Matrix {
    private double[][] data;  // закрытый массив
    private int rows, cols;

    // конструктор
    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0)
            throw new IllegalArgumentException("Недопустимые размеры");
        this.rows = rows;
        this.cols = cols;
        data = new double[rows][cols];
    }

    // записать значение
    public void set(int r, int c, double v) {
        if (r < 0 || r >= rows || c < 0 || c >= cols)
            throw new IllegalArgumentException("Недопустимый индекс");
        data[r][c] = v;
    }

    // прочитать значение
    public double get(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols)
            throw new IllegalArgumentException("Недопустимый индекс");
        return data[r][c];
    }

    // кол-во элементов
    public int size() { return rows * cols; }

    // сумма всех
    public double sum() {
        double s = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                s += data[i][j];
        return s;
    }

    // умножить на число
    public void multiplyBy(double k) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] *= k;
    }

    // прибавить число
    public void addToAll(double k) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] += k;
    }

    // вывод
    public void print() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++)
                System.out.print(data[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Matrix m = new Matrix(2, 3);
        m.set(0,0,1); m.set(0,1,2); m.set(0,2,3);
        m.set(1,0,4); m.set(1,1,5); m.set(1,2,6);
        m.print();
        System.out.println("size=" + m.size() + " sum=" + m.sum());
        m.multiplyBy(2); m.print();
        m.addToAll(10); m.print();
    }
}