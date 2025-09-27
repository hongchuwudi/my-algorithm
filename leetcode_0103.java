import java.util.*;

public class leetcode_0103 {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // 测试用例1: 标准测试
        TreeNode root1 = createTree(new Integer[]{3, 9, 20, null, null, 15, 7});
        System.out.println("Test 1: [3, 9, 20, null, null, 15, 7]");
        System.out.println(solution.zigzagLevelOrder(root1));

        // 测试用例2: 单个节点
        TreeNode root2 = new TreeNode(1);
        System.out.println("Test 2: [1]");
        System.out.println(solution.zigzagLevelOrder(root2));

        // 测试用例3: 空树
        TreeNode root3 = null;
        System.out.println("Test 3: []");
        System.out.println(solution.zigzagLevelOrder(root3));

        // 测试用例4: 完全二叉树
        TreeNode root4 = createTree(new Integer[]{1, 2, 3, 4, 5, 6, 7});
        System.out.println("Test 4: [1, 2, 3, 4, 5, 6, 7]");
        System.out.println(solution.zigzagLevelOrder(root4));

        // 测试用例5: 只有左子树
        TreeNode root5 = createTree(new Integer[]{1, 2, null, 3});
        System.out.println("Test 5: [1, 2, null, 3]");
        System.out.println(solution.zigzagLevelOrder(root5));
    }

    private static TreeNode createTree(Integer[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();
            if (values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }
        return root;
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            if (!leftToRight) {
                Collections.reverse(currentLevel);
            }
            result.add(currentLevel);
            leftToRight = !leftToRight;
        }

        return result;
    }
}

class Submission1 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            if (!leftToRight) {
                Collections.reverse(currentLevel);
            }
            result.add(currentLevel);
            leftToRight = !leftToRight;
        }
        return result;
    }
}
