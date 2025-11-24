import java.util.Stack;

public class leetcode_0155 {
    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        
        // 测试用例1: 基本操作
        System.out.println("测试用例1: 基本操作");
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println("push(-2), push(0), push(-3)");
        System.out.println("getMin(): " + minStack.getMin()); // -3
        minStack.pop();
        System.out.println("pop()");
        System.out.println("top(): " + minStack.top()); // 0
        System.out.println("getMin(): " + minStack.getMin()); // -2
        System.out.println();
        
        // 测试用例2: 多次push相同值
        System.out.println("测试用例2: 多次push相同值");
        MinStack minStack2 = new MinStack();
        minStack2.push(5);
        minStack2.push(5);
        minStack2.push(5);
        System.out.println("push(5), push(5), push(5)");
        System.out.println("getMin(): " + minStack2.getMin()); // 5
        minStack2.pop();
        System.out.println("pop()");
        System.out.println("getMin(): " + minStack2.getMin()); // 5
        System.out.println();
        
        // 测试用例3: 空栈操作
        System.out.println("测试用例3: 空栈操作");
        MinStack minStack3 = new MinStack();
        try {
            minStack3.pop();
        } catch (Exception e) {
            System.out.println("pop() on empty stack: 异常");
        }
        try {
            minStack3.top();
        } catch (Exception e) {
            System.out.println("top() on empty stack: 异常");
        }
        try {
            minStack3.getMin();
        } catch (Exception e) {
            System.out.println("getMin() on empty stack: 异常");
        }
    }
    
    // 提交代码
    static class Submission1 {
        class MinStack {
            private Stack<Integer> stack;
            private Stack<Integer> minStack;
            
            public MinStack() {
                stack = new Stack<>();
                minStack = new Stack<>();
            }
            
            public void push(int val) {
                stack.push(val);
                if (minStack.isEmpty() || val <= minStack.peek()) minStack.push(val);
            }
            
            public void pop() {
                if (stack.pop().equals(minStack.peek())) minStack.pop();
            }
            
            public int top() {
                return stack.peek();
            }
            
            public int getMin() {
                return minStack.peek();
            }
        }
    }
    
    // 解答
    static class MinStack {
        private Stack<Integer> stack;
        private Stack<Integer> minStack;
        
        public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }
        
        public void push(int val) {
            stack.push(val);
            // 只有当新值小于等于当前最小值时，才压入minStack
            if (minStack.isEmpty() || val <= minStack.peek()) minStack.push(val);
        }
        
        public void pop() {
            // 如果弹出的是当前最小值，minStack也需要弹出
            if (stack.pop().equals(minStack.peek())) minStack.pop();
        }
        
        public int top() {
            return stack.peek();
        }
        
        public int getMin() {
            return minStack.peek();
        }
    }
}