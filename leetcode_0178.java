public class leetcode_0178 {
    public static void main(String[] args) {
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("SQL语句:");
        System.out.println(Solution.getSQL());
        System.out.println();
        
        // 测试用例2: 解释
        System.out.println("测试用例2: 解释");
        System.out.println(Solution.getExplanation());
    }
    
    // 提交代码
    static class Submission1 {
        // SQL代码
        public static String getSQL() {
            return "SELECT score, DENSE_RANK() OVER (ORDER BY score DESC) AS rank FROM Scores";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT score, DENSE_RANK() OVER (ORDER BY score DESC) AS rank FROM Scores";
        }
        
        public static String getExplanation() {
            return "使用DENSE_RANK()窗口函数，按分数降序排序，相同分数会获得相同的排名，且排名是连续的。";
        }
    }
}