package aula20;

public class Matriz {
    public static void main(String[] args) {
        int[][] matrix = new int[4][2];

        System.out.println(matrix.length);
        System.out.println(matrix[3].length);

        matrix[0][0] = 42;
        matrix[0][1] = 42;

        matrix[1][0] = 43;
        matrix[1][1] = 43;

        matrix[2][0] = 44;
        matrix[2][1] = 44;

        matrix[3][0] = 45;
        matrix[3][1] = 45;

        for (int[] line: matrix) {
            for (int row: line) {
                System.out.println(row);
            }
        }
    }
}
