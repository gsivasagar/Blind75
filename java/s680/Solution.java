package Java.s680;

class Solution {
    public boolean validPalindrome(String s) {
        int start = 0, end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) == s.charAt(end)) {
                start++;
                end--;
            } else {
                return isPal(start + 1, end, s) || isPal(start, end - 1, s);
            }
        }
        return true;
    }

    private boolean isPal(int i, int j, String s) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            } else {
                i++;
                j--;
            }
        }
        return true;
    }
}
//Input: s = "abca"
//Output: true
//Time:- O(n), Space:- O(1)
