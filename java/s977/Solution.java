package Java.s977;

import java.util.Arrays;

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] squares = new int[n];
        for (int i = 0; i < n; i++) {
            squares[i] = nums[i] * nums[i];
        }
        Arrays.sort(squares);
        return squares;
    }
}
//Input: nums = [-4,-1,0,3,10]
//Output: [0,1,9,16,100]
//Time:- O(nlogn), Space:- O(n)
