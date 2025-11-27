public class leetcode_0175 {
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
            return "SELECT p.firstName, p.lastName, a.city, a.state " +
                   "FROM Person p " +
                   "LEFT JOIN Address a " +
                   "ON p.personId = a.personId";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT p.firstName, p.lastName, a.city, a.state " +
                   "FROM Person p " +
                   "LEFT JOIN Address a " +
                   "ON p.personId = a.personId";
        }
        
        public static String getExplanation() {
            return "使用LEFT JOIN确保即使Address表中没有对应记录，Person表中的所有记录都会被返回。";
        }
    }
}