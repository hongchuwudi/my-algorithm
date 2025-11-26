import java.util.Stack;

public class leetcode_0173 {
    public static void main(String[] args) {
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        TreeNode root1 = new TreeNode(7);
        root1.left = new TreeNode(3);
        root1.right = new TreeNode(15);
        root1.right.left = new TreeNode(9);
        root1.right.right = new TreeNode(20);
        
        BSTIterator iterator = new BSTIterator(root1);
        System.out.println("next(): " + iterator.next()); // 3
        System.out.println("next(): " + iterator.next()); // 7
        System.out.println("hasNext(): " + iterator.hasNext()); // true
        System.out.println("next(): " + iterator.next()); // 9
        System.out.println("hasNext(): " + iterator.hasNext()); // true
        System.out.println("next(): " + iterator.next()); // 15
        System.out.println("hasNext(): " + iterator.hasNext()); // true
        System.out.println("next(): " + iterator.next()); // 20
        System.out.println("hasNext(): " + iterator.hasNext()); // false
        System.out.println();
        
        // 测试用例2: 空树
        System.out.println("测试用例2: 空树");
        BSTIterator iterator2 = new BSTIterator(null);
        System.out.println("hasNext(): " + iterator2.hasNext()); // false
    }
    
    // 提交代码
    static class Submission1 {
        class BSTIterator {
            private Stack<TreeNode> stack;
            
            public BSTIterator(TreeNode root) {
                stack = new Stack<>();
                pushLeft(root);
            }
            
            public int next() {
                TreeNode node = stack.pop();
                pushLeft(node.right);
                return node.val;
            }
            
            public boolean hasNext() {
                return !stack.isEmpty();
            }
            
            private void pushLeft(TreeNode node) {
                while (node != null) {
                    stack.push(node);
                    node = node.left;
                }
            }
        }
    }
    
    // 解答
    static class BSTIterator {
        private Stack<TreeNode> stack;
        
        public BSTIterator(TreeNode root) {
            stack = new Stack<>();
            // 初始化时将所有左子节点压入栈
            pushLeft(root);
        }
        
        public int next() {
            // 弹出栈顶节点（当前最小节点）
            TreeNode node = stack.pop();
            // 如果有右子树，将右子树的所有左子节点压入栈
            pushLeft(node.right);
            return node.val;
        }
        
        public boolean hasNext() {
            return !stack.isEmpty();
        }
        
        // 辅助方法：将节点及其所有左子节点压入栈
        private void pushLeft(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }
    }
    
    // 树节点
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
}