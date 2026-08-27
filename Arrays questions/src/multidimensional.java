import java.util.Scanner;

public class multidimensional {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of m and n");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int max= 0;
        int[][] accounts = new int[m][n];

        System.out.println("fill the array");
        for(int i = 0;i<m; i++){
            for (int j = 0; j < n; j++) {
                accounts[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum = sum + accounts[i][j];
            }

            System.out.println(max+" "+ sum);
            if (sum > max) max = sum;
        }
        System.out.println(max);
    }
}
