import java.util.*;

public class leetcode_0281 {
    public static void main(String[] args) {
        // 测试用例
        List<Integer> v1 = Arrays.asList(1, 2);
        List<Integer> v2 = Arrays.asList(3, 4, 5, 6);
        ZigzagIterator i = new ZigzagIterator(v1, v2);
        System.out.println("输入: v1 = [1,2], v2 = [3,4,5,6]");
        System.out.print("输出: ");
        while (i.hasNext()) {
            System.out.print(i.next() + " ");
        }
        System.out.println();
    }
    
    // 提交代码
    static class Submission1 {
        static class ZigzagIterator {
            private Iterator<Integer> it1;
            private Iterator<Integer> it2;
            private boolean flag;
            
            public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
                it1 = v1.iterator();
                it2 = v2.iterator();
                flag = true;
            }
            
            public int next() {
                if (!hasNext()) throw new NoSuchElementException();
                if (flag) {
                    if (it1.hasNext()) {
                        flag = false;
                        return it1.next();
                    } else {
                        flag = false;
                        return it2.next();
                    }
                } else {
                    if (it2.hasNext()) {
                        flag = true;
                        return it2.next();
                    } else {
                        flag = true;
                        return it1.next();
                    }
                }
            }
            
            public boolean hasNext() {
                return it1.hasNext() || it2.hasNext();
            }
        }
    }
    
    // 解答
    static class ZigzagIterator {
        private Iterator<Integer> it1;
        private Iterator<Integer> it2;
        private boolean flag;
        
        public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
            it1 = v1.iterator();
            it2 = v2.iterator();
            flag = true; // 标记当前应该从哪个迭代器获取元素
        }
        
        public int next() {
            if (!hasNext()) throw new NoSuchElementException();
            if (flag) {
                if (it1.hasNext()) {
                    flag = false;
                    return it1.next();
                } else {
                    flag = false;
                    return it2.next();
                }
            } else {
                if (it2.hasNext()) {
                    flag = true;
                    return it2.next();
                } else {
                    flag = true;
                    return it1.next();
                }
            }
        }
        
        public boolean hasNext() {
            return it1.hasNext() || it2.hasNext();
        }
    }
}