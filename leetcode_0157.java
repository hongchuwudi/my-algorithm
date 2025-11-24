public class leetcode_0157 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 读取4个字符
        System.out.println("测试用例1: 读取4个字符");
        Reader reader1 = new Reader("abcd");
        char[] buf1 = new char[4];
        int len1 = solution.read(buf1, 4);
        System.out.println("读取长度: " + len1);
        System.out.println("读取内容: " + new String(buf1, 0, len1));
        System.out.println();
        
        // 测试用例2: 读取超过输入长度
        System.out.println("测试用例2: 读取超过输入长度");
        Reader reader2 = new Reader("abc");
        char[] buf2 = new char[5];
        int len2 = solution.read(buf2, 5);
        System.out.println("读取长度: " + len2);
        System.out.println("读取内容: " + new String(buf2, 0, len2));
        System.out.println();
        
        // 测试用例3: 读取0个字符
        System.out.println("测试用例3: 读取0个字符");
        Reader reader3 = new Reader("test");
        char[] buf3 = new char[3];
        int len3 = solution.read(buf3, 0);
        System.out.println("读取长度: " + len3);
        System.out.println("读取内容: " + new String(buf3, 0, len3));
        System.out.println();
        
        // 测试用例4: 空输入
        System.out.println("测试用例4: 空输入");
        Reader reader4 = new Reader("");
        char[] buf4 = new char[3];
        int len4 = solution.read(buf4, 3);
        System.out.println("读取长度: " + len4);
        System.out.println("读取内容: " + new String(buf4, 0, len4));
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
        public int read(char[] buf, int n) {
            char[] temp = new char[4];
            int total = 0;
            while (total < n) {
                int count = read4(temp);
                if (count == 0) break;
                int copy = Math.min(count, n - total);
                System.arraycopy(temp, 0, buf, total, copy);
                total += copy;
            }
            return total;
        }
        
        // 模拟read4方法
        public int read4(char[] buf) {
            // 实际中由系统提供
            return 0;
        }
    }
    
    // 解答
    static class Solution {
        public int read(char[] buf, int n) {
            char[] temp = new char[4]; // 临时缓冲区
            int total = 0; // 已读取的总字符数
            
            while (total < n) {
                int count = read4(temp); // 调用read4读取最多4个字符
                
                if (count == 0) break; // 没有更多字符可读
                
                // 计算本次需要复制的字符数
                int copy = Math.min(count, n - total);
                // 复制到目标缓冲区
                System.arraycopy(temp, 0, buf, total, copy);
                total += copy;
            }
            
            return total;
        }
        
        // 模拟read4方法
        public int read4(char[] buf) {
            // 实际中由系统提供
            return 0;
        }
    }
}