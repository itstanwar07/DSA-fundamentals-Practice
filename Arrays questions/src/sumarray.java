import java.util.Arrays;
import java.util.Scanner;

public class sumarray {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of rows ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        int[] ans = new int[nums.length];
        System.out.print("Enter the elements in the array ");
        for(int i =0; i<nums.length; i++){
            nums[i]= sc.nextInt();
        }
        int[] cnum = new int[nums.length];
        cnum = nums;
        for(int i = 0; i<nums.length; i++){
            int sum = 0;
            for (int j = 0; j <=i; j++) {
                sum = sum +cnum[j];

            }
            ans[i]=sum;
        }
        System.out.println(Arrays.toString(ans));
    }
}
