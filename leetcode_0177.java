public class leetcode_0177 {
    public static void main(String[] args) {
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("SQL函数:");
        System.out.println(Solution.getSQLFunction());
        System.out.println();
        
        // 测试用例2: 解释
        System.out.println("测试用例2: 解释");
        System.out.println(Solution.getExplanation());
    }
    
    // 提交代码
    static class Submission1 {
        // SQL函数
        public static String getSQLFunction() {
            return "CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT\n" +
                   "BEGIN\n" +
                   "    DECLARE offset_val INT;\n" +
                   "    SET offset_val = N - 1;\n" +
                   "    RETURN (\n" +
                   "        SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET offset_val\n" +
                   "    );\n" +
                   "END";
        }
    }
    
    // 解答
    static class Solution {
        public static String getSQLFunction() {
            return "CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT\n" +
                   "BEGIN\n" +
                   "    DECLARE offset_val INT;\n" +
                   "    SET offset_val = N - 1;\n" +
                   "    RETURN (\n" +
                   "        SELECT DISTINCT salary FROM Employee ORDER BY salary DESC LIMIT 1 OFFSET offset_val\n" +
                   "    );\n" +
                   "END";
        }
        
        public static String getExplanation() {
            return "创建一个函数，接受参数N，计算偏移量为N-1，然后查询去重后的薪资，按降序排序，跳过偏移量个结果后取第一个，即为第N高的薪资。";
        }
    }
}