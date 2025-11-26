import java.util.HashMap;
import java.util.Map;

public class leetcode_0170 {
    public static void main(String[] args) {
        TwoSum twoSum = new TwoSum();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        twoSum.add(1);
        twoSum.add(3);
        twoSum.add(5);
        System.out.println("add(1), add(3), add(5)");
        System.out.println("find(4): " + twoSum.find(4)); // true
        System.out.println("find(7): " + twoSum.find(7)); // false
        System.out.println();
        
        // 测试用例2: 重复元素
        System.out.println("测试用例2: 重复元素");
        TwoSum twoSum2 = new TwoSum();
        twoSum2.add(2);
        twoSum2.add(2);
        twoSum2.add(3);
        System.out.println("add(2), add(2), add(3)");
        System.out.println("find(4): " + twoSum2.find(4)); // true
        System.out.println("find(5): " + twoSum2.find(5)); // true
        System.out.println();
        
        // 测试用例3: 负数
        System.out.println("测试用例3: 负数");
        TwoSum twoSum3 = new TwoSum();
        twoSum3.add(-1);
        twoSum3.add(0);
        twoSum3.add(1);
        System.out.println("add(-1), add(0), add(1)");
        System.out.println("find(0): " + twoSum3.find(0)); // true
        System.out.println("find(2): " + twoSum3.find(2)); // false
    }
    
    // 提交代码
    static class Submission1 {
        class TwoSum {
            private Map<Integer, Integer> map;
            
            public TwoSum() {
                map = new HashMap<>();
            }
            
            public void add(int number) {
                map.put(number, map.getOrDefault(number, 0) + 1);
            }
            
            public boolean find(int value) {
                for (int num : map.keySet()) {
                    int complement = value - num;
                    if (complement == num) {
                        if (map.get(num) > 1) return true;
                    } else if (map.containsKey(complement)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }
    
    // 解答
    static class TwoSum {
        private Map<Integer, Integer> map; // 存储数字及其出现次数
        
        public TwoSum() {
            map = new HashMap<>();
        }
        
        public void add(int number) {
            // 更新数字的出现次数
            map.put(number, map.getOrDefault(number, 0) + 1);
        }
        
        public boolean find(int value) {
            // 遍历所有数字，查找是否存在互补数
            for (int num : map.keySet()) {
                int complement = value - num;
                
                // 如果互补数等于当前数字，需要至少出现两次
                if (complement == num) {
                    if (map.get(num) > 1) return true;
                }
                // 否则，只需要互补数存在即可
                else if (map.containsKey(complement)) {
                    return true;
                }
            }
            
            return false;
        }
    }
}