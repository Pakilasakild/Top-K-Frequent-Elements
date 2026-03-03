import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] nums = {5, 2, 4, 6, 3, 5, 2, 4, 2, 1, 2, 3, 2, 4, 5, 3, 2, 5, 4, 2};
        int[] ans = topKFrequent(nums, 3);
        for (int n : ans)
        {
            System.out.print(n + " ");
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<int[]> arr = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            arr.add(new int[] {entry.getValue(), entry.getKey()});
        }
        arr.sort((a, b) -> b[0] - a[0]);

        for (int i = 0; i < k; i++){
            ans[i] = arr.get(i)[1];
        }
        return ans;
    }
}