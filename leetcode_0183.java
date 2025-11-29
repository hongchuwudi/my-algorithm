public class leetcode_0183 {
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
            return "SELECT name AS Customers FROM Customers WHERE id NOT IN (SELECT customerId FROM Orders)";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT name AS Customers FROM Customers WHERE id NOT IN (SELECT customerId FROM Orders)";
        }
        
        public static String getExplanation() {
            return "使用NOT IN子查询，找出所有不在Orders表customerId中的Customers.id对应的客户。";
        }
    }
}