public class leetcode_0184 {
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
                   "WHERE (e.departmentId, e.salary) IN (SELECT departmentId, MAX(salary) FROM Employee GROUP BY departmentId)";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary " +
                   "FROM Employee e JOIN Department d ON e.departmentId = d.id " +
                   "WHERE (e.departmentId, e.salary) IN (SELECT departmentId, MAX(salary) FROM Employee GROUP BY departmentId)";
        }
        
        public static String getExplanation() {
            return "先通过子查询找出每个部门的最高薪资，然后将Employee表与Department表连接，筛选出薪资等于对应部门最高薪资的员工。";
        }
    }
}