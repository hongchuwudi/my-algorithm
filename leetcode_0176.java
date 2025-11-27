public class leetcode_0176 {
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
            return "SELECT (SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET 1) AS SecondHighestSalary";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT (SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET 1) AS SecondHighestSalary";
        }
        
        public static String getExplanation() {
            return "使用子查询先按薪资降序排序，去重后跳过第一个结果（最高薪资），获取第二个结果（第二高薪资）。如果不存在第二高薪资，子查询会返回NULL，外层查询会正确处理这种情况。";
        }
    }
}