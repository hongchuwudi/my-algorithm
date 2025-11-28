public class leetcode_0181 {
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
            return "SELECT e1.name AS Employee " +
                   "FROM Employee e1, Employee e2 " +
                   "WHERE e1.managerId = e2.id AND e1.salary > e2.salary";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT e1.name AS Employee " +
                   "FROM Employee e1, Employee e2 " +
                   "WHERE e1.managerId = e2.id AND e1.salary > e2.salary";
        }
        
        public static String getExplanation() {
            return "通过自连接Employee表，将员工与其经理进行比较，找出薪资高于经理的员工。";
        }
    }
}