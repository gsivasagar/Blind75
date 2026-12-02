package Java.s733;

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    private static final int[][] DIRS = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if (original == color) return image;

        int m = image.length, n = image[0].length;
        Queue<int[]> q = new LinkedList<>();
        image[sr][sc] = color;
        q.offer(new int[] { sr, sc });

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] d : DIRS) {
                int p = cur[0] + d[0], k = cur[1] + d[1];
                if (p >= 0 && p < m && k >= 0 && k < n && image[p][k] == original) {
                    image[p][k] = color;
                    q.offer(new int[] { p, k });
                }
            }
        }
        return image;
    }
}
//Input: image = [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, color = 2
//Output: [[2,2,2],[2,2,0],[2,0,1]]
//Time:- O(m*n), Space:- O(m*n)
