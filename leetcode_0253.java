import java.util.Arrays;
import java.util.PriorityQueue;

public class leetcode_0253 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] intervals1 = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("输入: [[0,30],[5,10],[15,20]]");
        System.out.println("输出: " + solution.minMeetingRooms(intervals1));
        System.out.println();
        
        // 测试用例2: 无重叠
        int[][] intervals2 = {{7, 10}, {2, 4}};
        System.out.println("输入: [[7,10],[2,4]]");
        System.out.println("输出: " + solution.minMeetingRooms(intervals2));
    }
    
    // 提交代码
    static class Submission1 {
        public int minMeetingRooms(int[][] intervals) {
            if (intervals == null || intervals.length == 0) return 0;
            Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            heap.offer(intervals[0][1]);
            for (int i = 1; i < intervals.length; i++) {
                if (intervals[i][0] >= heap.peek()) heap.poll();
                heap.offer(intervals[i][1]);
            }
            return heap.size();
        }
    }
    
    // 解答
    static class Solution {
        public int minMeetingRooms(int[][] intervals) {
            if (intervals == null || intervals.length == 0) return 0;
            
            // 按照会议开始时间排序
            Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
            
            // 使用最小堆记录会议结束时间
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            heap.offer(intervals[0][1]);
            
            for (int i = 1; i < intervals.length; i++) {
                // 如果当前会议开始时间大于等于最早结束时间，复用会议室
                if (intervals[i][0] >= heap.peek()) heap.poll();
                // 添加当前会议的结束时间
                heap.offer(intervals[i][1]);
            }
            
            // 堆的大小就是需要的最少会议室数量
            return heap.size();
        }
    }
}