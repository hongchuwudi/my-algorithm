import java.util.List;

public class leetcode_0251 {
    public static void main(String[] args) {
        // 测试用例
        List<List<Integer>> vec2d = List.of(
            List.of(1, 2),
            List.of(3),
            List.of(4, 5, 6)
        );
        Vector2D iterator = new Vector2D(vec2d);
        
        System.out.println("输入: [[1,2],[3],[4,5,6]]");
        System.out.println("next(): " + iterator.next());
        System.out.println("next(): " + iterator.next());
        System.out.println("next(): " + iterator.next());
        System.out.println("hasNext(): " + iterator.hasNext());
        System.out.println("hasNext(): " + iterator.hasNext());
        System.out.println("next(): " + iterator.next());
        System.out.println("next(): " + iterator.next());
        System.out.println("hasNext(): " + iterator.hasNext());
    }
    
    // 提交代码
    static class Submission1 {
        static class Vector2D {
            private List<List<Integer>> vec2d;
            private int row;
            private int col;
            
            public Vector2D(List<List<Integer>> vec2d) {
                this.vec2d = vec2d;
                this.row = 0;
                this.col = 0;
            }
            
            public int next() {
                if (!hasNext()) throw new RuntimeException("No more elements");
                int value = vec2d.get(row).get(col);
                col++;
                return value;
            }
            
            public boolean hasNext() {
                while (row < vec2d.size() && (vec2d.get(row) == null || col >= vec2d.get(row).size())) {
                    row++;
                    col = 0;
                }
                return row < vec2d.size();
            }
        }
    }
    
    // 解答
    static class Vector2D {
        private List<List<Integer>> vec2d;
        private int row;
        private int col;
        
        public Vector2D(List<List<Integer>> vec2d) {
            this.vec2d = vec2d;
            this.row = 0;
            this.col = 0;
        }
        
        public int next() {
            if (!hasNext()) throw new RuntimeException("No more elements");
            int value = vec2d.get(row).get(col);
            col++;
            return value;
        }
        
        public boolean hasNext() {
            // 跳过空行或已遍历完的行
            while (row < vec2d.size() && (vec2d.get(row) == null || col >= vec2d.get(row).size())) {
                row++;
                col = 0;
            }
            return row < vec2d.size();
        }
    }
}