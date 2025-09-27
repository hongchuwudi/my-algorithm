import java.util.*;

public class leetcode_0106 {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // 测试用例1: 标准测试
        int[] inorder1 = {9, 3, 15, 20, 7};
        int[] postorder1 = {9, 15, 7, 20, 3};
        System.out.println("Test 1: inorder=[9,3,15,20,7], postorder=[9,15,7,20,3]");
        TreeNode root1 = solution.buildTree(inorder1, postorder1);
        printInorder(root1);

        // 测试用例2: 单个节点
        int[] inorder2 = {1};
        int[] postorder2 = {1};
        System.out.println("Test 2: inorder=[1], postorder=[1]");
        TreeNode root2 = solution.buildTree(inorder2, postorder2);
        printInorder(root2);

        // 测试用例3: 只有左子树
        int[] inorder3 = {3, 2, 1};
        int[] postorder3 = {3, 2, 1};
        System.out.println("Test 3: inorder=[3,2,1], postorder=[3,2,1]");
        TreeNode root3 = solution.buildTree(inorder3, postorder3);
        printInorder(root3);

        // 测试用例4: 只有右子树
        int[] inorder4 = {1, 2, 3};
        int[] postorder4 = {3, 2, 1};
        System.out.println("Test 4: inorder=[1,2,3], postorder=[3,2,1]");
        TreeNode root4 = solution.buildTree(inorder4, postorder4);
        printInorder(root4);

        // 测试用例5: 完全二叉树
        int[] inorder5 = {4, 2, 5, 1, 6, 3, 7};
        int[] postorder5 = {4, 5, 2, 6, 7, 3, 1};
        System.out.println("Test 5: inorder=[4,2,5,1,6,3,7], postorder=[4,5,2,6,7,3,1]");
        TreeNode root5 = solution.buildTree(inorder5, postorder5);
        printInorder(root5);
    }

    private static void printInorder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        System.out.println(result);
    }

    private static void inorder(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || inorder.length == 0) {
            return null;
        }
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return buildTreeHelper(inorder, 0, inorder.length - 1, postorder, 0, postorder.length - 1, inorderMap);
    }

    private TreeNode buildTreeHelper(int[] inorder, int inStart, int inEnd,
                                     int[] postorder, int postStart, int postEnd,
                                     Map<Integer, Integer> inorderMap) {
        if (inStart > inEnd || postStart > postEnd) {
            return null;
        }

        int rootVal = postorder[postEnd];
        TreeNode root = new TreeNode(rootVal);
        int rootIndex = inorderMap.get(rootVal);
        int leftSize = rootIndex - inStart;

        root.left = buildTreeHelper(inorder, inStart, rootIndex - 1,
                                    postorder, postStart, postStart + leftSize - 1, inorderMap);
        root.right = buildTreeHelper(inorder, rootIndex + 1, inEnd,
                                     postorder, postStart + leftSize, postEnd - 1, inorderMap);

        return root;
    }
}

class Submission1 {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || inorder.length == 0) {
            return null;
        }
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return buildTreeHelper(inorder, 0, inorder.length - 1, postorder, 0, postorder.length - 1, inorderMap);
    }

    private TreeNode buildTreeHelper(int[] inorder, int inStart, int inEnd,
                                     int[] postorder, int postStart, int postEnd,
                                     Map<Integer, Integer> inorderMap) {
        if (inStart > inEnd || postStart > postEnd) {
            return null;
        }
        int rootVal = postorder[postEnd];
        TreeNode root = new TreeNode(rootVal);
        int rootIndex = inorderMap.get(rootVal);
        int leftSize = rootIndex - inStart;
        root.left = buildTreeHelper(inorder, inStart, rootIndex - 1,
                                    postorder, postStart, postStart + leftSize - 1, inorderMap);
        root.right = buildTreeHelper(inorder, rootIndex + 1, inEnd,
                                     postorder, postStart + leftSize, postEnd - 1, inorderMap);
        return root;
    }
}
