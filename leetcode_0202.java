public class leetcode_0202 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 19是快乐数
        int n1 = 19;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.isHappy(n1));
        System.out.println();
        
        // 测试用例2: 2不是快乐数
        int n2 = 2;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.isHappy(n2));
        System.out.println();
        
        // 测试用例3: 1是快乐数
        int n3 = 1;
        System.out.println("输入: " + n3);
        System.out.println("输出: " + solution.isHappy(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isHappy(int n) {
            int slow = n;
            int fast = getNext(n);
            while (fast != 1 && slow != fast) {
                slow = getNext(slow);
                fast = getNext(getNext(fast));
            }
            return fast == 1;
        }
        
        private int getNext(int n) {
            int sum = 0;
            while (n > 0) {
                int d = n % 10;
                sum += d * d;
                n /= 10;
            }
            return sum;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isHappy(int n) {
            // 使用快慢指针检测循环
            int slow = n;
            int fast = getNext(n);
            
            while (fast != 1 && slow != fast) {
                slow = getNext(slow);
                fast = getNext(getNext(fast));
            }
            
            return fast == 1;
        }
        
        // 计算各位数字平方和
        private int getNext(int n) {
            int sum = 0;
            while (n > 0) {
                int d = n % 10;
                sum += d * d;
                n /= 10;
            }
            return sum;
        }
    }
}