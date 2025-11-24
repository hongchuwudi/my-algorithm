public class leetcode_0158 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 多次调用
        System.out.println("测试用例1: 多次调用");
        Reader reader1 = new Reader("abcdefghij");
        char[] buf1 = new char[3];
        int len1 = solution.read(buf1, 3);
        System.out.println("第一次读取3个字符: " + new String(buf1, 0, len1));
        
        char[] buf2 = new char[4];
        int len2 = solution.read(buf2, 4);
        System.out.println("第二次读取4个字符: " + new String(buf2, 0, len2));
        
        char[] buf3 = new char[3];
        int len3 = solution.read(buf3, 3);
        System.out.println("第三次读取3个字符: " + new String(buf3, 0, len3));
        System.out.println();
        
        // 测试用例2: 读取超过输入长度
        System.out.println("测试用例2: 读取超过输入长度");
        Solution solution2 = new Solution();
        Reader reader2 = new Reader("test");
        char[] buf4 = new char[5];
        int len4 = solution2.read(buf4, 5);
        System.out.println("读取5个字符: " + new String(buf4, 0, len4));
    }
    
    // 模拟Reader类
    static class Reader {
        private String content;
        private int index;
        
        public Reader(String content) {
            this.content = content;
            this.index = 0;
        }
        
        public int read4(char[] buf) {
            int count = 0;
            while (count < 4 && index < content.length()) {
                buf[count] = content.charAt(index);
                count++;
                index++;
            }
            return count;
        }
    }
    
    // 提交代码
    static class Submission1 {
        private char[] temp = new char[4];
        private int tempPtr = 0;
        private int tempCount = 0;
        
        public int read(char[] buf, int n) {
            int total = 0;
            while (total < n) {
                if (tempPtr == 0) tempCount = read4(temp);
                if (tempCount == 0) break;
                
                while (total < n && tempPtr < tempCount) {
                    buf[total++] = temp[tempPtr++];
                }
                
                if (tempPtr == tempCount) tempPtr = 0;
            }
            return total;
        }
        
        // 模拟read4方法
        public int read4(char[] buf) {
            return 0;
        }
    }
    
    // 解答
    static class Solution {
        // 保存上次read4的结果和当前指针位置
        private char[] temp = new char[4];
        private int tempPtr = 0; // 当前读取到temp数组的位置
        private int tempCount = 0; // 上次read4返回的字符数
        
        public int read(char[] buf, int n) {
            int total = 0; // 已读取的总字符数
            
            while (total < n) {
                // 如果temp中没有数据，调用read4填充
                if (tempPtr == 0) tempCount = read4(temp);
                
                // 如果没有更多字符可读，break
                if (tempCount == 0) break;
                
                // 从temp中读取字符到buf
                while (total < n && tempPtr < tempCount) {
                    buf[total++] = temp[tempPtr++];
                }
                
                // 如果temp中的字符已经读完，重置指针
                if (tempPtr == tempCount) tempPtr = 0;
            }
            
            return total;
        }
        
        // 模拟read4方法
        public int read4(char[] buf) {
            return 0;
        }
    }
}