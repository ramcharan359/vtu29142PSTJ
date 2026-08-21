package observatintask;

import java.util.Arrays;
import java.util.Scanner;

public class task1ob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        double[] salaries = new double[n];
        for (int i = 0; i < n; i++) {
            salaries[i] = sc.nextDouble();
        }
        
        int[] updatedSalaries = Arrays.stream(salaries)
                                      .mapToInt(s -> (int)(s * 1.10)) .toArray();
        
        for (int i = 0; i < n; i++) {
            System.out.print(updatedSalaries[i] + (i == n - 1 ? "" : " "));
        }
    }
}
