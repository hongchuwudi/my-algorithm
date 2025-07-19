import java.util.*;

public class leetcode_0058 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        String s1 = "Hello World";
        System.out.println("Test 1: \"Hello World\"");
        System.out.println(solution.lengthOfLastWord(s1));
        
        // 测试用例2: 多个空格
        String s2 = "   fly me   to   the moon  ";
        System.out.println("Test 2: \"   fly me   to   the moon  \");
        System.out.println(solution.lengthOfLastWord(s2));
        
        // 测试用例3: 单个单词
        String s3 = "a";
        System.out.println("Test 3: \"a\"");
        System.out.println(solution.lengthOfLastWord(s3));
        
        // 测试用例4: 空字符串
        String s4 = "";
        System.out.println("Test 4: \"\"");
        System.out.println(solution.lengthOfLastWord(s4));
        
        // 测试用例5: 连续空格
        String s5 = "   ";
        System.out.println("Test 5: \"   \");
        System.out.println(solution.lengthOfLastWord(s5));
    }
}

class Solution {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;
        
        // 跳过末尾的空格
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        
        // 计算最后一个单词的长度
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        
        return length;
    }
}

// 提交答案
class Submission1 {
    public int lengthOfLastWord(String s) {
        int length = 0;
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }
}