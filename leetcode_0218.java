import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Comparator;

public class leetcode_0218 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] buildings1 = {
            {2, 9, 10},
            {3, 7, 15},
            {5, 12, 12},
            {15, 20, 10},
            {19, 24, 8}
        };
        System.out.println("输入: buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]");
        System.out.println("输出: " + solution.getSkyline(buildings1));
    }
    
    // 提交代码
    static class Submission1 {
        public List<List<Integer>> getSkyline(int[][] buildings) {
            List<List<Integer>> result = new ArrayList<>();
            List<int[]> events = new ArrayList<>();
            
            for (int[] building : buildings) {
                events.add(new int[]{building[0], -building[2]}); // 左端点，高度取负表示开始
                events.add(new int[]{building[1], building[2]});  // 右端点，高度取正表示结束
            }
            
            events.sort((a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                return a[1] - b[1];
            });
            
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
            maxHeap.offer(0);
            int prevHeight = 0;
            
            for (int[] event : events) {
                if (event[1] < 0) maxHeap.offer(-event[1]);
                else maxHeap.remove(event[1]);
                
                int currentHeight = maxHeap.peek();
                if (currentHeight != prevHeight) {
                    List<Integer> point = new ArrayList<>();
                    point.add(event[0]);
                    point.add(currentHeight);
                    result.add(point);
                    prevHeight = currentHeight;
                }
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<List<Integer>> getSkyline(int[][] buildings) {
            List<List<Integer>> result = new ArrayList<>();
            List<int[]> events = new ArrayList<>();
            
            // 构建事件列表
            for (int[] building : buildings) {
                events.add(new int[]{building[0], -building[2]}); // 左端点，高度取负表示开始
                events.add(new int[]{building[1], building[2]});  // 右端点，高度取正表示结束
            }
            
            // 按横坐标排序，横坐标相同则按事件类型排序（开始事件在前）
            events.sort((a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                return a[1] - b[1];
            });
            
            // 最大堆
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
            maxHeap.offer(0);
            int prevHeight = 0;
            
            for (int[] event : events) {
                if (event[1] < 0) maxHeap.offer(-event[1]); // 开始事件，添加高度
                else maxHeap.remove(event[1]); // 结束事件，移除高度
                
                int currentHeight = maxHeap.peek();
                if (currentHeight != prevHeight) {
                    List<Integer> point = new ArrayList<>();
                    point.add(event[0]);
                    point.add(currentHeight);
                    result.add(point);
                    prevHeight = currentHeight;
                }
            }
            
            return result;
        }
    }
}