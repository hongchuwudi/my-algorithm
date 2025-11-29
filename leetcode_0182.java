public class leetcode_0182 {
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
            return "SELECT email FROM Person GROUP BY email HAVING COUNT(email) > 1";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT email FROM Person GROUP BY email HAVING COUNT(email) > 1";
        }
        
        public static String getExplanation() {
            return "按email分组，使用HAVING子句筛选出出现次数大于1的email。";
        }
    }
}