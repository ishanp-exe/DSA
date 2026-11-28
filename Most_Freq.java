//https://leetcode.com/problems/frequency-of-the-most-frequent-element/description/

import java.util.*;
public class Most_Freq {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0, ans = 0;
        long sum = 0;

        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];

            while ((long) nums[r] * (r - l + 1) > sum + k) {
                sum -= nums[l++];
            }

            ans = Math.max(ans, r - l + 1);
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();

        int k = sc.nextInt();
        System.out.println(new Most_Freq().maxFrequency(nums, k));
    }
}