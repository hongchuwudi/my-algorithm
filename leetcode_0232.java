import java.util.Stack;

public class leetcode_0232 {
    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        System.out.println("队首元素: " + queue.peek());
        System.out.println("弹出元素: " + queue.pop());
        System.out.println("队列是否为空: " + queue.empty());
    }
    
    // 提交代码
    static class Submission1 {
        static class MyQueue {
            private Stack<Integer> inStack;
            private Stack<Integer> outStack;
            
            public MyQueue() {
                inStack = new Stack<>();
                outStack = new Stack<>();
            }
            
            public void push(int x) {
                inStack.push(x);
            }
            
            public int pop() {
                if (outStack.isEmpty()) {
                    while (!inStack.isEmpty()) {
                        outStack.push(inStack.pop());
                    }
                }
                return outStack.pop();
            }
            
            public int peek() {
                if (outStack.isEmpty()) {
                    while (!inStack.isEmpty()) {
                        outStack.push(inStack.pop());
                    }
                }
                return outStack.peek();
            }
            
            public boolean empty() {
                return inStack.isEmpty() && outStack.isEmpty();
            }
        }
    }
    
    // 解答
    static class MyQueue {
        private Stack<Integer> inStack; // 用于入队
        private Stack<Integer> outStack; // 用于出队
        
        public MyQueue() {
            inStack = new Stack<>();
            outStack = new Stack<>();
        }
        
        public void push(int x) {
            inStack.push(x);
        }
        
        public int pop() {
            // 如果outStack为空，将inStack的元素转移到outStack
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
            return outStack.pop();
        }
        
        public int peek() {
            // 如果outStack为空，将inStack的元素转移到outStack
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
            return outStack.peek();
        }
        
        public boolean empty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }
    }
}