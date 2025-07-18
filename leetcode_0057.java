import java.util.*;

public class leetcode_0057 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[][] intervals1 = {{1, 3}, {6, 9}};
        int[] newInterval1 = {2, 5};
        System.out.println("Test 1: intervals=[[1,3],[6,9]], newInterval=[2,5]");
        printIntervals(solution.insert(intervals1, newInterval1));
        
        // 测试用例2: 插入到末尾
        int[][] intervals2 = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newInterval2 = {13, 18};
        System.out.println("Test 2: intervals=[[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval=[13,18]");
        printIntervals(solution.insert(intervals2, newInterval2));
        
        // 测试用例3: 插入到开头
        int[][] intervals3 = {{3, 5}, {6, 9}};
        int[] newInterval3 = {1, 2};
        System.out.println("Test 3: intervals=[[3,5],[6,9]], newInterval=[1,2]");
        printIntervals(solution.insert(intervals3, newInterval3));
        
        // 测试用例4: 完全包含所有区间
        int[][] intervals4 = {{1, 3}, {4, 6}, {7, 9}};
        int[] newInterval4 = {0, 10};
        System.out.println("Test 4: intervals=[[1,3],[4,6],[7,9]], newInterval=[0,10]");
        printIntervals(solution.insert(intervals4, newInterval4));
        
        // 测试用例5: 空区间列表
        int[][] intervals5 = {};
        int[] newInterval5 = {5, 7};
        System.out.println("Test 5: intervals=[], newInterval=[5,7]");
        printIntervals(solution.insert(intervals5, newInterval5));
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
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;
        
        // 添加所有在新区间之前的区间
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }
        
        // 合并重叠的区间
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        
        // 添加合并后的新区间
        result.add(newInterval);
        
        // 添加剩余的区间
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        
        return result.toArray(new int[result.size()][]);
    }
}

// 提交答案
class Submission1 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }
        return result.toArray(new int[result.size()][]);
    }
}