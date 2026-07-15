import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int n;
        while (true) {
            System.out.print("Enter array size: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n > 0) break;
            } else sc.next();
            System.out.println("Invalid input!");
        }
        int[][] a = new int[n][n];
        System.out.println("Generated 2D Array:");
        System.out.print("    ");
        for (int i = 0; i < n; i++)
            System.out.printf("%4s", String.format("%02d", i));
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print("%02d ", i);
            for (int j = 0; j < n; j++) {
                a[i][j] = (r.nextInt(8) + 1) * 2;
                System.out.printf("%4d", a[i][j]);
            }
            System.out.println();
        }
        int x;
        while (true) {
            System.out.print("Enter a number to highlight");
            if (sc.hasNextInt()) {
                x = sc.nextInt();
                if (x >= 2 && x <= 16 && x % 2 == 0)
                    break;
            } else sc.next();
            System.out.println("Invalid input!");
        }
        int count = 0;
        System.out.prntln("\nHighlighted Array:\n");
        System.out.print("    ");
        for (int i = 0; i < n; i++)
            System.out.printf("%5s", String.format("%02d", i));
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (a[i][j] == x) {
                    System.out.printf("[%2d]", a[i][j]);
                    count++;
                } else
                    System.out.printf("%4d ", a[i][j]);
            }
            System.out.println();
        }
        System.out.println("Number " + x + " occurred " + count + " times.");
    }
}
