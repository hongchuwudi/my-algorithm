import java.util.*;

public class leetcode_0068 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        String[] words1 = {"This", "is", "an", "example", "of", "text", "justification."};
        int maxWidth1 = 16;
        System.out.println("Test 1: words=[This, is, an, example, of, text, justification.], maxWidth=16");
        System.out.println(solution.fullJustify(words1, maxWidth1));
        
        // 测试用例2: 最后一行
        String[] words2 = {"What", "must", "be", "acknowledgment", "shall", "be"};
        int maxWidth2 = 16;
        System.out.println("Test 2: words=[What, must, be, acknowledgment, shall, be], maxWidth=16");
        System.out.println(solution.fullJustify(words2, maxWidth2));
        
        // 测试用例3: 单个单词
        String[] words3 = {"Science", "is", "what", "we", "understand", "well", "enough", "to", "explain", "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"};
        int maxWidth3 = 20;
        System.out.println("Test 3: words=[Science, is, what, we, understand, well, enough, to, explain, to, a, computer., Art, is, everything, else, we, do], maxWidth=20");
        System.out.println(solution.fullJustify(words3, maxWidth3));
    }
}

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        int i = 0;
        
        while (i < n) {
            int j = i;
            int length = 0;
            
            // 计算当前行可以容纳的单词
            while (j < n && length + words[j].length() + (j - i) <= maxWidth) {
                length += words[j].length();
                j++;
            }
            
            // 构建当前行
            StringBuilder sb = new StringBuilder();
            int wordsCount = j - i;
            int spaces = maxWidth - length;
            
            // 如果是最后一行或者只有一个单词，左对齐
            if (j == n || wordsCount == 1) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        sb.append(" ");
                    }
                }
                // 补足空格
                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }
            } else {
                // 计算每个间隔的空格数
                int spacePerGap = spaces / (wordsCount - 1);
                int extraSpaces = spaces % (wordsCount - 1);
                
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        // 添加空格
                        for (int s = 0; s < spacePerGap; s++) {
                            sb.append(" ");
                        }
                        // 添加额外的空格
                        if (extraSpaces > 0) {
                            sb.append(" ");
                            extraSpaces--;
                        }
                    }
                }
            }
            
            result.add(sb.toString());
            i = j;
        }
        
        return result;
    }
}

// 提交答案
class Submission1 {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        int i = 0;
        while (i < n) {
            int j = i;
            int length = 0;
            while (j < n && length + words[j].length() + (j - i) <= maxWidth) {
                length += words[j].length();
                j++;
            }
            StringBuilder sb = new StringBuilder();
            int wordsCount = j - i;
            int spaces = maxWidth - length;
            if (j == n || wordsCount == 1) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        sb.append(" ");
                    }
                }
                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }
            } else {
                int spacePerGap = spaces / (wordsCount - 1);
                int extraSpaces = spaces % (wordsCount - 1);
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        for (int s = 0; s < spacePerGap; s++) {
                            sb.append(" ");
                        }
                        if (extraSpaces > 0) {
                            sb.append(" ");
                            extraSpaces--;
                        }
                    }
                }
            }
            result.add(sb.toString());
            i = j;
        }
        return result;
    }
}