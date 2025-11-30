public class leetcode_0185 {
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
            return "SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary " +
                   "FROM Employee e JOIN Department d ON e.departmentId = d.id " +
                   "WHERE (SELECT COUNT(DISTINCT salary) FROM Employee WHERE departmentId = e.departmentId AND salary > e.salary) < 3";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary " +
                   "FROM Employee e JOIN Department d ON e.departmentId = d.id " +
                   "WHERE (SELECT COUNT(DISTINCT salary) FROM Employee WHERE departmentId = e.departmentId AND salary > e.salary) < 3";
        }
        
        public static String getExplanation() {
            return "对于每个员工，计算其部门中薪资高于他的不同薪资的数量，如果这个数量小于3，则说明该员工的薪资在部门中排名前三。";
        }
    }
}