import java.util.*;

public class leetcode_0056 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[][] intervals1 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println("Test 1: [[1,3],[2,6],[8,10],[15,18]]");
        printIntervals(solution.merge(intervals1));
        
        // 测试用例2: 重叠测试
        int[][] intervals2 = {{1, 4}, {4, 5}};
        System.out.println("Test 2: [[1,4],[4,5]]");
        printIntervals(solution.merge(intervals2));
        
        // 测试用例3: 无重叠
        int[][] intervals3 = {{1, 2}, {3, 4}, {5, 6}};
        System.out.println("Test 3: [[1,2],[3,4],[5,6]]");
        printIntervals(solution.merge(intervals3));
        
        // 测试用例4: 完全包含
        int[][] intervals4 = {{1, 10}, {2, 3}, {4, 5}, {6, 7}};
        System.out.println("Test 4: [[1,10],[2,3],[4,5],[6,7]]");
        printIntervals(solution.merge(intervals4));
        
        // 测试用例5: 单个区间
        int[][] intervals5 = {{1, 5}};
        System.out.println("Test 5: [[1,5]]");
        printIntervals(solution.merge(intervals5));
    }
    
    private static void printIntervals(int[][] intervals) {
        System.out.print("[");
        for (int i = 0; i < intervals.length; i++) {
            System.out.print("[" + intervals[i][0] + "," + intervals[i][1] + "]");
            if (i < intervals.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}

class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }
        
        // 按照起始位置排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        
        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);
        
        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];
            
            if (nextStart <= currentEnd) {
                // 有重叠，更新结束位置
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // 无重叠，添加新的区间
                currentInterval = interval;
                merged.add(currentInterval);
            }
        }
        
        return merged.toArray(new int[merged.size()][]);
    }
}

// 提交答案
class Submission1 {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);
        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];
            if (nextStart <= currentEnd) {
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                currentInterval = interval;
                merged.add(currentInterval);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}