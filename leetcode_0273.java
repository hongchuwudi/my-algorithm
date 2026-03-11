public class leetcode_0273 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int num1 = 123;
        System.out.println("输入: " + num1);
        System.out.println("输出: " + solution.numberToWords(num1));
        System.out.println();
        
        // 测试用例2: 包含零
        int num2 = 12345;
        System.out.println("输入: " + num2);
        System.out.println("输出: " + solution.numberToWords(num2));
        System.out.println();
        
        // 测试用例3: 大数字
        int num3 = 1234567;
        System.out.println("输入: " + num3);
        System.out.println("输出: " + solution.numberToWords(num3));
        System.out.println();
        
        // 测试用例4: 零
        int num4 = 0;
        System.out.println("输入: " + num4);
        System.out.println("输出: " + solution.numberToWords(num4));
    }
    
    // 提交代码
    static class Submission1 {
        private final String[] LESS_THAN_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        private final String[] TENS = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        private final String[] THOUSANDS = {"", "Thousand", "Million", "Billion"};
        
        public String numberToWords(int num) {
            if (num == 0) return "Zero";
            int i = 0;
            String words = "";
            while (num > 0) {
                if (num % 1000 != 0) {
                    words = helper(num % 1000) + THOUSANDS[i] + " " + words;
                }
                num /= 1000;
                i++;
            }
            return words.trim();
        }
        
        private String helper(int num) {
            if (num == 0) return "";
            else if (num < 20) return LESS_THAN_20[num] + " ";
            else if (num < 100) return TENS[num / 10] + " " + helper(num % 10);
            else return LESS_THAN_20[num / 100] + " Hundred " + helper(num % 100);
        }
    }
    
    // 解答
    static class Solution {
        private final String[] LESS_THAN_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        private final String[] TENS = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        private final String[] THOUSANDS = {"", "Thousand", "Million", "Billion"};
        
        public String numberToWords(int num) {
            if (num == 0) return "Zero";
            
            int i = 0;
            String words = "";
            
            // 每三位处理一次
            while (num > 0) {
                if (num % 1000 != 0) {
                    words = helper(num % 1000) + THOUSANDS[i] + " " + words;
                }
                num /= 1000;
                i++;
            }
            
            return words.trim();
        }
        
        private String helper(int num) {
            if (num == 0) return "";
            else if (num < 20) return LESS_THAN_20[num] + " ";
            else if (num < 100) return TENS[num / 10] + " " + helper(num % 10);
            else return LESS_THAN_20[num / 100] + " Hundred " + helper(num % 100);
        }
    }
}