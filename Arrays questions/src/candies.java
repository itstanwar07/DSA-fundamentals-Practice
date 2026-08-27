//Leetcode #1431 Kids With the Greatest Number of Candies

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class candies {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of kids");
        int n = sc.nextInt();
        int[] candies = new int[n];
        int[] temp = new int[n];
        temp = candies;

        List<Boolean> result = new ArrayList<>();
        System.out.println("Enter the number of extracandies");
        int extracandies = sc.nextInt();

        System.out.println("Enter the numner of candies each student have");
        for (int i = 0; i < n; i++) {
            candies[i] = sc.nextInt();
        }

        int maxcandies = temp[0];
        for (int i = 0; i < n; i++) {
            if(candies[i]>maxcandies) maxcandies=candies[i];
        }

//        checking number of candles for each kid in this only checking for extracandies too

        for (int i = 0; i < n; i++) {
            if(candies[i] + extracandies >= maxcandies) result.add(true);
            else result.add(false);
        }
        System.out.println(result);
    }
}
