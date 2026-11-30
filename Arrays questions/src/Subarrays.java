import java.util.ArrayList;
import java.util.List;

public class Subarrays {
    public static List<List<Integer>> getSubarrays(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                List<Integer> sub = new ArrayList<>();
                for (int k = i; k <= j; k++) {
                    sub.add(arr[k]);
                }
                ans.add(sub);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println(getSubarrays(arr));
    }
}
