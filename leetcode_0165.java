public class leetcode_0165 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("version1 = '1.01', version2 = '1.001' → " + solution.compareVersion("1.01", "1.001"));
        System.out.println();
        
        // 测试用例2: 版本号长度不同
        System.out.println("测试用例2: 版本号长度不同");
        System.out.println("version1 = '1.0', version2 = '1.0.0' → " + solution.compareVersion("1.0", "1.0.0"));
        System.out.println();
        
        // 测试用例3: 版本号比较
        System.out.println("测试用例3: 版本号比较");
        System.out.println("version1 = '0.1', version2 = '1.1' → " + solution.compareVersion("0.1", "1.1"));
        System.out.println("version1 = '1.1', version2 = '0.1' → " + solution.compareVersion("1.1", "0.1"));
        System.out.println("version1 = '1.2', version2 = '1.1' → " + solution.compareVersion("1.2", "1.1"));
        System.out.println();
        
        // 测试用例4: 复杂版本号
        System.out.println("测试用例4: 复杂版本号");
        System.out.println("version1 = '1.0.1', version2 = '1' → " + solution.compareVersion("1.0.1", "1"));
        System.out.println("version1 = '7.5.2.4', version2 = '7.5.3' → " + solution.compareVersion("7.5.2.4", "7.5.3"));
    }
    
    // 提交代码
    static class Submission1 {
        public int compareVersion(String version1, String version2) {
            String[] v1 = version1.split("\\.");
            String[] v2 = version2.split("\\.");
            
            int maxLength = Math.max(v1.length, v2.length);
            for (int i = 0; i < maxLength; i++) {
                int num1 = i < v1.length ? Integer.parseInt(v1[i]) : 0;
                int num2 = i < v2.length ? Integer.parseInt(v2[i]) : 0;
                
                if (num1 > num2) return 1;
                if (num1 < num2) return -1;
            }
            
            return 0;
        }
    }
    
    // 解答
    static class Solution {
        public int compareVersion(String version1, String version2) {
            // 将版本号按点分割成数组
            String[] v1 = version1.split("\\.");
            String[] v2 = version2.split("\\.");
            
            // 遍历到较长的数组长度
            int maxLength = Math.max(v1.length, v2.length);
            for (int i = 0; i < maxLength; i++) {
                // 对于超出长度的部分，视为0
                int num1 = i < v1.length ? Integer.parseInt(v1[i]) : 0;
                int num2 = i < v2.length ? Integer.parseInt(v2[i]) : 0;
                
                // 比较当前版本号部分
                if (num1 > num2) return 1;
                if (num1 < num2) return -1;
            }
            
            // 所有部分都相等
            return 0;
        }
    }
}