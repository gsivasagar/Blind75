package Java.s977;

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length, leftIdx = n - 1;
        int start = 0, end = n - 1;
        int[] squares = new int[n];
        while (start <= end) {
            int left = nums[start] * nums[start];
            int right = nums[end] * nums[end];
            if (left < right) {
                squares[leftIdx] = right;
                end--;
            } else {
                squares[leftIdx] = left;
                start++;
            }
            leftIdx--;
        }
        return squares;
    }
}
//Input: nums = [-4,-1,0,3,10]
//Output: [0,1,9,16,100]
//Time:- O(n), Space:- O(1)
