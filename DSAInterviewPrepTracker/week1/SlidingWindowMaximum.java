package DSAInterviewPrepTracker.week1;

import java.util.*;

/**
 * Q11) You are given an array of integers nums, there is a sliding window of size k which is moving from the very
 * left of the array to the very right. You can only see the k numbers in the window. Each time the
 * sliding window moves right by one position.
 *
 * Return the max sliding window.
 */
public class SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || k <= 0) return new int[0];

        int n = nums.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>(); // stores indices

        for (int i = 0; i < n; i++) {
            // Remove indices out of the current window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // Remove indices whose corresponding values are less than nums[i]
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(i);

            // Record max value for the window
            if (i >= k - 1) {
                ans[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return ans;
    }


    public int[] maxSlidingWindowRightApproach(int[] nums, int k) {
        int n=nums.length;

        if(n==0 || k==0)
        {
            return new int[0];
        }
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = nums[0];
        right[n - 1] = nums[n - 1];

        // Build left and right arrays
        for (int i = 1; i < n; i++) {
            // From left to right
            if (i % k == 0) {
                left[i] = nums[i];  // Start of a block
            } else {
                left[i] = Math.max(left[i - 1], nums[i]);
            }

            // From right to left
            int j = n - i - 1;
            if ((j + 1) % k == 0) {
                right[j] = nums[j];  // End of a block
            } else {
                right[j] = Math.max(right[j + 1], nums[j]);
            }
        }

        // Compute max in each window
        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            result[i] = Math.max(right[i], left[i + k - 1]);
        }
        return result;
    }

    public static void main(String[] args) {

        int [] in = {7,2,4};

        SlidingWindowMaximum slm = new SlidingWindowMaximum();

        int [] ans = slm.maxSlidingWindow(in,2);

        Arrays.stream(ans).forEach(p -> System.out.println(p));
    }
}
