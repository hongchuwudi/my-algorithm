import java.util.*;

public class leetcode_0149 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] points = {{1,1},{2,2},{3,3}};
        System.out.println(solution.maxPoints(points));
    }
}

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;
        int max = 0;
        for (int i = 0; i < n; i++) {
            Map<String, Integer> map = new HashMap<>();
            int same = 0, vertical = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                if (dx == 0 && dy == 0) {
                    same++;
                } else if (dx == 0) {
                    vertical++;
                } else {
                    int gcd = gcd(dx, dy);
                    String key = (dy / gcd) + "/" + (dx / gcd);
                    map.put(key, map.getOrDefault(key, 0) + 1);
                }
            }
            int localMax = vertical;
            for (int count : map.values()) {
                localMax = Math.max(localMax, count);
            }
            max = Math.max(max, localMax + same + 1);
        }
        return max;
    }
    
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
