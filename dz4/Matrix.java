/*
 * Задание 1: класс Matrix с закрытым двумерным массивом double.
 * - конструктор принимает строки и столбцы
 * - методы: set, get, size, sum, multiplyBy, addToAll
 * - операции меняют исходную матрицу
 * - при ошибках кидаем IllegalArgumentException
 */

public class Matrix {
    private final double[][] data;
    private final int rows;
    private final int cols;

    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Размеры должны быть положительными");
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public int size() {
        return rows * cols;
    }

    public void set(int r, int c, double v) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new IndexOutOfBoundsException("Индекс (" + r + "," + c + ") вне матрицы " + rows + "x" + cols);
        }
        data[r][c] = v;
    }

    public double get(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) {
            throw new IndexOutOfBoundsException("Индекс (" + r + "," + c + ") вне матрицы " + rows + "x" + cols);
        }
        return data[r][c];
    }

    public double sum() {
        double s = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                s += data[i][j];
        return s;
    }

    public void multiplyBy(double k) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] *= k;
    }

    public void addToEach(double v) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] += v;
    }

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
}