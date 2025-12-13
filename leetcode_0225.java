import java.util.LinkedList;
import java.util.Queue;

public class leetcode_0225 {
    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        System.out.println("栈顶元素: " + stack.top());
        System.out.println("弹出元素: " + stack.pop());
        System.out.println("栈是否为空: " + stack.empty());
    }
    
    // 提交代码
    static class Submission1 {
        static class MyStack {
            private Queue<Integer> queue;
            
            public MyStack() {
                queue = new LinkedList<>();
            }
            
            public void push(int x) {
                queue.offer(x);
                for (int i = 0; i < queue.size() - 1; i++) {
                    queue.offer(queue.poll());
                }
            }
            
            public int pop() {
                return queue.poll();
            }
            
            public int top() {
                return queue.peek();
            }
            
            public boolean empty() {
                return queue.isEmpty();
            }
        }
    }
    
    // 解答
    static class MyStack {
        private Queue<Integer> queue;
        
        public MyStack() {
            queue = new LinkedList<>();
        }
        
        public void push(int x) {
            // 将新元素加入队列
            queue.offer(x);
            // 将队列中除了新元素外的所有元素重新入队，使新元素在队首
            for (int i = 0; i < queue.size() - 1; i++) {
                queue.offer(queue.poll());
            }
        }
        
        public int pop() {
            return queue.poll();
        }
        
        public int top() {
            return queue.peek();
        }
        
        public boolean empty() {
            return queue.isEmpty();
        }
    }
}