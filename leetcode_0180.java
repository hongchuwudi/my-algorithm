public class leetcode_0180 {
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
            return "SELECT DISTINCT l1.num AS ConsecutiveNums " +
                   "FROM Logs l1, Logs l2, Logs l3 " +
                   "WHERE l1.id = l2.id - 1 AND l2.id = l3.id - 1 " +
                   "AND l1.num = l2.num AND l2.num = l3.num";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQL() {
            return "SELECT DISTINCT l1.num AS ConsecutiveNums " +
                   "FROM Logs l1, Logs l2, Logs l3 " +
                   "WHERE l1.id = l2.id - 1 AND l2.id = l3.id - 1 " +
                   "AND l1.num = l2.num AND l2.num = l3.num";
        }
        
        public static String getExplanation() {
            return "通过自连接三个Logs表，找到连续三行id递增且num相同的记录，然后去重得到结果。";
        }
    }
}