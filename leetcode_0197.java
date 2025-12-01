public class leetcode_0197 {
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
            return "SELECT w1.id FROM Weather w1, Weather w2 WHERE DATEDIFF(w1.recordDate, w2.recordDate) = 1 AND w1.temperature > w2.temperature";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT w1.id FROM Weather w1, Weather w2 WHERE DATEDIFF(w1.recordDate, w2.recordDate) = 1 AND w1.temperature > w2.temperature";
        }
        
        public static String getExplanation() {
            return "通过自连接Weather表，找出日期差为1且温度更高的记录。";
        }
    }
}