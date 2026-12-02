package Java.s242;

import java.util.Arrays;

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] cs = s.toCharArray();
        char[] ct = t.toCharArray();
        Arrays.sort(cs);
        Arrays.sort(ct);
        System.out.println(Arrays.toString(cs) + " " + Arrays.toString(ct));
        for (int i = 0; i < s.length(); i++) {
            if (cs[i] != ct[i]) {
                return false;
            }
        }
        return true;
    }
}
//Input: s = "anagram", t = "nagaram"
//Output: true
//Time:- O(nlogn), Space:- O(n)
