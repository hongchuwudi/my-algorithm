import java.util.PriorityQueue;

public class leetcode_0295 {
    public static void main(String[] args) {
        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(1);
        medianFinder.addNum(2);
        System.out.println("添加1和2后，中位数: " + medianFinder.findMedian()); // 1.5
        medianFinder.addNum(3);
        System.out.println("添加3后，中位数: " + medianFinder.findMedian()); // 2
    }
    
    // 提交代码
    static class Submission1 {
        static class MedianFinder {
            private PriorityQueue<Integer> maxHeap; // 存储较小的一半元素
            private PriorityQueue<Integer> minHeap; // 存储较大的一半元素
            
            public MedianFinder() {
                maxHeap = new PriorityQueue<>((a, b) -> b - a);
                minHeap = new PriorityQueue<>();
            }
            
            public void addNum(int num) {
                maxHeap.offer(num);
                minHeap.offer(maxHeap.poll());
                if (maxHeap.size() < minHeap.size()) {
                    maxHeap.offer(minHeap.poll());
                }
            }
            
            public double findMedian() {
                if (maxHeap.size() > minHeap.size()) {
                    return maxHeap.peek();
                } else {
                    return (maxHeap.peek() + minHeap.peek()) / 2.0;
                }
            }
        }
    }
    
    // 解答
    static class MedianFinder {
        private PriorityQueue<Integer> maxHeap; // 存储较小的一半元素
        private PriorityQueue<Integer> minHeap; // 存储较大的一半元素
        
        public MedianFinder() {
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
            minHeap = new PriorityQueue<>();
        }
        
        public void addNum(int num) {
            // 先加入最大堆
            maxHeap.offer(num);
            // 再将最大堆的顶元素移到最小堆
            minHeap.offer(maxHeap.poll());
            // 保持最大堆的大小等于或比最小堆大1
            if (maxHeap.size() < minHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }
        
        public double findMedian() {
            if (maxHeap.size() > minHeap.size()) {
                // 奇数个元素，返回最大堆的顶
                return maxHeap.peek();
            } else {
                // 偶数个元素，返回两个堆顶的平均值
                return (maxHeap.peek() + minHeap.peek()) / 2.0;
            }
        }
    }
}