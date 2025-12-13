public class leetcode_0223 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 两个矩形有重叠
        int A1 = -3, B1 = 0, C1 = 3, D1 = 4;
        int E1 = 0, F1 = -1, G1 = 9, H1 = 2;
        System.out.println("输入: A = " + A1 + ", B = " + B1 + ", C = " + C1 + ", D = " + D1 + ", E = " + E1 + ", F = " + F1 + ", G = " + G1 + ", H = " + H1);
        System.out.println("输出: " + solution.computeArea(A1, B1, C1, D1, E1, F1, G1, H1));
        System.out.println();
        
        // 测试用例2: 两个矩形无重叠
        int A2 = 0, B2 = 0, C2 = 2, D2 = 2;
        int E2 = 3, F2 = 3, G2 = 5, H2 = 5;
        System.out.println("输入: A = " + A2 + ", B = " + B2 + ", C = " + C2 + ", D = " + D2 + ", E = " + E2 + ", F = " + F2 + ", G = " + G2 + ", H = " + H2);
        System.out.println("输出: " + solution.computeArea(A2, B2, C2, D2, E2, F2, G2, H2));
        System.out.println();
        
        // 测试用例3: 两个矩形完全重叠
        int A3 = 0, B3 = 0, C3 = 2, D3 = 2;
        int E3 = 0, F3 = 0, G3 = 2, H3 = 2;
        System.out.println("输入: A = " + A3 + ", B = " + B3 + ", C = " + C3 + ", D = " + D3 + ", E = " + E3 + ", F = " + F3 + ", G = " + G3 + ", H = " + H3);
        System.out.println("输出: " + solution.computeArea(A3, B3, C3, D3, E3, F3, G3, H3));
    }
    
    // 提交代码
    static class Submission1 {
        public int computeArea(int A, int B, int C, int D, int E, int F, int G, int H) {
            int area1 = (C - A) * (D - B);
            int area2 = (G - E) * (H - F);
            
            int overlapX = Math.max(0, Math.min(C, G) - Math.max(A, E));
            int overlapY = Math.max(0, Math.min(D, H) - Math.max(B, F));
            int overlapArea = overlapX * overlapY;
            
            return area1 + area2 - overlapArea;
        }
    }
    
    // 解答
    static class Solution {
        public int computeArea(int A, int B, int C, int D, int E, int F, int G, int H) {
            // 计算两个矩形的面积
            int area1 = (C - A) * (D - B);
            int area2 = (G - E) * (H - F);
            
            // 计算重叠部分的宽度和高度
            int overlapX = Math.max(0, Math.min(C, G) - Math.max(A, E));
            int overlapY = Math.max(0, Math.min(D, H) - Math.max(B, F));
            int overlapArea = overlapX * overlapY;
            
            // 总面积 = 两个矩形面积之和 - 重叠面积
            return area1 + area2 - overlapArea;
        }
    }
}