import java.util.Arrays;
import java.util.Scanner;

public class matrix {

    static int[][] originalMatrix = {
        {9, 2, 8, 4},
        {5, 1, 7, 3},
        {6, 4, 2, 9},
        {1, 8, 5, 6}
    };
    
    static int[][] matrix = cloneMatrix(originalMatrix);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean mainRunning = true;

        while (mainRunning) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Sort");
            System.out.println("2. Rotate");
            System.out.println("3. Traversal");
            System.out.println("4. Print matrix in spiral form");
            System.out.println("5. Transpose matrix");
            System.out.println("6. Quit");
            System.out.println("0. Reset Matrix to Original");
            System.out.print("Pilih menu (0-6): ");
            
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "6":
                    mainRunning = false;
                    System.out.println("Keluar dari program. Dadah!");
                    break;
                case "0":
                    matrix = cloneMatrix(originalMatrix);
                    printMatrix("Reset Matrix");
                    break;
                    
                case "1":
                    boolean sortRunning = true;
                    while (sortRunning) {
                        System.out.println("\n--- Sub-menu: SORT ---");
                        System.out.println("a. Sort row-wise");
                        System.out.println("b. Sort column-wise");
                        System.out.println("0. Kembali ke Main Menu");
                        System.out.print("Pilih: ");
                        String sub = scanner.nextLine().trim().toLowerCase();
                        
                        switch (sub) {
                            case "a": sortRowWise(); printMatrix("Sorted Row-wise"); sortRunning = false; break;
                            case "b": sortColWise(); printMatrix("Sorted Column-wise"); sortRunning = false; break;
                            case "0": sortRunning = false; break;
                            default: System.out.println("Tidak valid.");
                        }
                    }
                    break;

                case "2":
                    boolean rotateRunning = true;
                    while (rotateRunning) {
                        System.out.println("\n--- Sub-menu: ROTATE ---");
                        System.out.println("a. Clockwise by 1");
                        System.out.println("b. Counter-Clockwise by 1");
                        System.out.println("c. Rotate by 90 degrees");
                        System.out.println("d. Rotate by 180 degrees");
                        System.out.println("0. Kembali ke Main Menu");
                        System.out.print("Pilih: ");
                        String sub = scanner.nextLine().trim().toLowerCase();
                        
                        switch (sub) {
                            case "a": rotateCW1(); printMatrix("Rotated Clockwise by 1"); rotateRunning = false; break;
                            case "b": rotateCCW1(); printMatrix("Rotated Counter-Clockwise by 1"); rotateRunning = false; break;
                            case "c": rotate90(); printMatrix("Rotated 90 Degrees"); rotateRunning = false; break;
                            case "d": rotate180(); printMatrix("Rotated 180 Degrees"); rotateRunning = false; break;
                            case "0": rotateRunning = false; break;
                            default: System.out.println("Tidak valid.");
                        }
                    }
                    break;

                case "3":
                    boolean travRunning = true;
                    while (travRunning) {
                        System.out.println("\n--- Sub-menu: TRAVERSAL ---");
                        System.out.println("a. Row-wise");
                        System.out.println("b. Column-wise");
                        System.out.println("0. Kembali ke Main Menu");
                        System.out.print("Pilih: ");
                        String sub = scanner.nextLine().trim().toLowerCase();
                        
                        switch (sub) {
                            case "a": rowWiseTraversal(); travRunning = false; break;
                            case "b": colWiseTraversal(); travRunning = false; break;
                            case "0": travRunning = false; break;
                            default: System.out.println("Tidak valid.");
                        }
                    }
                    break;

                case "4":
                    spiralPrint(); break;
                case "5":
                    transpose(); printMatrix("Transposed Matrix"); break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }
        scanner.close();
    }

    // --- UTILS DAN OPERASI MATRIKS (Tetap sama seperti sebelumnya) ---
    static void printMatrix(String title) {
        System.out.println("\n--- " + title + " ---");
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
        System.out.println("---------------");
    }

    static int[][] cloneMatrix(int[][] src) {
        int[][] dest = new int[src.length][src[0].length];
        for (int i = 0; i < src.length; i++) {
            System.arraycopy(src[i], 0, dest[i], 0, src[0].length);
        }
        return dest;
    }

    static void sortRowWise() {
        for (int[] row : matrix) Arrays.sort(row);
    }

    static void sortColWise() {
        int rows = matrix.length; int cols = matrix[0].length;
        for (int j = 0; j < cols; j++) {
            int[] col = new int[rows];
            for (int i = 0; i < rows; i++) col[i] = matrix[i][j];
            Arrays.sort(col);
            for (int i = 0; i < rows; i++) matrix[i][j] = col[i];
        }
    }

    static void rotateCW1() {
        int rows = matrix.length, cols = matrix[0].length;
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        while (left < right && top < bottom) {
            int prev = matrix[top + 1][left];
            for (int i = left; i <= right; i++) { int curr = matrix[top][i]; matrix[top][i] = prev; prev = curr; }
            top++;
            for (int i = top; i <= bottom; i++) { int curr = matrix[i][right]; matrix[i][right] = prev; prev = curr; }
            right--;
            for (int i = right; i >= left; i--) { int curr = matrix[bottom][i]; matrix[bottom][i] = prev; prev = curr; }
            bottom--;
            for (int i = bottom; i >= top; i--) { int curr = matrix[i][left]; matrix[i][left] = prev; prev = curr; }
            left++;
        }
    }

    static void rotateCCW1() {
        int rows = matrix.length, cols = matrix[0].length;
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        while (left < right && top < bottom) {
            int prev = matrix[top][left + 1];
            for (int i = top; i <= bottom; i++) { int curr = matrix[i][left]; matrix[i][left] = prev; prev = curr; }
            left++;
            for (int i = left; i <= right; i++) { int curr = matrix[bottom][i]; matrix[bottom][i] = prev; prev = curr; }
            bottom--;
            for (int i = bottom; i >= top; i--) { int curr = matrix[i][right]; matrix[i][right] = prev; prev = curr; }
            right--;
            for (int i = right; i >= left; i--) { int curr = matrix[top][i]; matrix[top][i] = prev; prev = curr; }
            top++;
        }
    }

    static void transpose() {
        int rows = matrix.length; int cols = matrix[0].length;
        int[][] temp = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) temp[j][i] = matrix[i][j];
        }
        matrix = temp;
    }

    static void rotate90() {
        transpose();
        for (int i = 0; i < matrix.length; i++) {
            int start = 0, end = matrix[i].length - 1;
            while (start < end) {
                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;
                start++; end--;
            }
        }
    }

    static void rotate180() {
        rotate90();
        rotate90();
    }

    static void rowWiseTraversal() {
        System.out.print("\nRow-wise:\n");
        for (int[] row : matrix) {
            for (int val : row) System.out.print(val + " ");
        }
        System.out.println("\n");
    }

    static void colWiseTraversal() {
        System.out.print("\nColumn-wise:\n");
        for (int j = 0; j < matrix[0].length; j++) {
            for (int i = 0; i < matrix.length; i++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println("\n");
    }

    static void spiralPrint() {
        int rows = matrix.length, cols = matrix[0].length;
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        System.out.print("\nSpiral Form:\n");
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) System.out.print(matrix[top][i] + " ");
            top++;
            for (int i = top; i <= bottom; i++) System.out.print(matrix[i][right] + " ");
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) System.out.print(matrix[bottom][i] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) System.out.print(matrix[i][left] + " ");
                left++;
            }
        }
        System.out.println("\n");
    }
}