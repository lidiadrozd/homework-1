/*
 * Задание 4: Для квадратной матрицы нечётного порядка вывести элементы
 * по спирали по часовой стрелке, начиная с A_1,1.
 */
package pr3;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[][] m = new int[n][n];
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                m[i][j] = s.nextInt();

        // границы матрицы, которые будем сужать
        int top = 0, bot = n - 1, left = 0, right = n - 1;

        while(top <= bot && left <= right) {
            // вправо по верхней строке
            for(int i = left; i <= right; i++) System.out.print(m[top][i] + " ");
            top++;
            // вниз по правому столбцу
            for(int i = top; i <= bot; i++) System.out.print(m[i][right] + " ");
            right--;
            // влево по нижней строке
            if(top <= bot) {
                for(int i = right; i >= left; i--) System.out.print(m[bot][i] + " ");
                bot--;
            }
            // вверх по левому столбцу
            if(left <= right) {
                for(int i = bot; i >= top; i--) System.out.print(m[i][left] + " ");
                left++;
            }
        }
    }
}