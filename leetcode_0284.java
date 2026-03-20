import java.util.Iterator;

public class leetcode_0284 {
    public static void main(String[] args) {
        // 测试用例
        Iterable<Integer> iterable = new Iterable<Integer>() {
            @Override
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() {
                    private int[] nums = {1, 2, 3};
                    private int index = 0;
                    
                    @Override
                    public boolean hasNext() {
                        return index < nums.length;
                    }
                    
                    @Override
                    public Integer next() {
                        return nums[index++];
                    }
                };
            }
        };
        
        PeekingIterator pi = new PeekingIterator(iterable.iterator());
        System.out.println("输入: [1, 2, 3]");
        System.out.println("peek(): " + pi.peek());
        System.out.println("next(): " + pi.next());
        System.out.println("peek(): " + pi.peek());
        System.out.println("next(): " + pi.next());
        System.out.println("next(): " + pi.next());
        System.out.println("hasNext(): " + pi.hasNext());
    }
    
    // 提交代码
    static class Submission1 {
        static class PeekingIterator implements Iterator<Integer> {
            private Iterator<Integer> iterator;
            private Integer nextElement;
            
            public PeekingIterator(Iterator<Integer> iterator) {
                this.iterator = iterator;
                if (iterator.hasNext()) nextElement = iterator.next();
            }
            
            public Integer peek() {
                return nextElement;
            }
            
            @Override
            public Integer next() {
                Integer result = nextElement;
                nextElement = iterator.hasNext() ? iterator.next() : null;
                return result;
            }
            
            @Override
            public boolean hasNext() {
                return nextElement != null;
            }
        }
    }
    
    // 解答
    static class PeekingIterator implements Iterator<Integer> {
        private Iterator<Integer> iterator;
        private Integer nextElement;
        
        public PeekingIterator(Iterator<Integer> iterator) {
            this.iterator = iterator;
            // 预取第一个元素
            if (iterator.hasNext()) nextElement = iterator.next();
        }
        
        // 返回下一个元素但不消费它
        public Integer peek() {
            return nextElement;
        }
        
        @Override
        public Integer next() {
            Integer result = nextElement;
            // 预取下一个元素
            nextElement = iterator.hasNext() ? iterator.next() : null;
            return result;
        }
        
        @Override
        public boolean hasNext() {
            return nextElement != null;
        }
    }
}