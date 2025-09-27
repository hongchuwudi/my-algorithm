import java.util.*;

public class leetcode_0105 {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // 测试用例1: 标准测试
        int[] preorder1 = {3, 9, 20, 15, 7};
        int[] inorder1 = {9, 3, 15, 20, 7};
        System.out.println("Test 1: preorder=[3,9,20,15,7], inorder=[9,3,15,20,7]");
        TreeNode root1 = solution.buildTree(preorder1, inorder1);
        printInorder(root1);

        // 测试用例2: 单个节点
        int[] preorder2 = {1};
        int[] inorder2 = {1};
        System.out.println("Test 2: preorder=[1], inorder=[1]");
        TreeNode root2 = solution.buildTree(preorder2, inorder2);
        printInorder(root2);

        // 测试用例3: 只有左子树
        int[] preorder3 = {1, 2, 3};
        int[] inorder3 = {3, 2, 1};
        System.out.println("Test 3: preorder=[1,2,3], inorder=[3,2,1]");
        TreeNode root3 = solution.buildTree(preorder3, inorder3);
        printInorder(root3);

        // 测试用例4: 只有右子树
        int[] preorder4 = {1, 2, 3};
        int[] inorder4 = {1, 2, 3};
        System.out.println("Test 4: preorder=[1,2,3], inorder=[1,2,3]");
        TreeNode root4 = solution.buildTree(preorder4, inorder4);
        printInorder(root4);

        // 测试用例5: 完全二叉树
        int[] preorder5 = {1, 2, 4, 5, 3, 6, 7};
        int[] inorder5 = {4, 2, 5, 1, 6, 3, 7};
        System.out.println("Test 5: preorder=[1,2,4,5,3,6,7], inorder=[4,2,5,1,6,3,7]");
        TreeNode root5 = solution.buildTree(preorder5, inorder5);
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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return buildTreeHelper(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, inorderMap);
    }

    private TreeNode buildTreeHelper(int[] preorder, int preStart, int preEnd,
                                     int[] inorder, int inStart, int inEnd,
                                     Map<Integer, Integer> inorderMap) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }

        int rootVal = preorder[preStart];
        TreeNode root = new TreeNode(rootVal);
        int rootIndex = inorderMap.get(rootVal);
        int leftSize = rootIndex - inStart;

        root.left = buildTreeHelper(preorder, preStart + 1, preStart + leftSize,
                                    inorder, inStart, rootIndex - 1, inorderMap);
        root.right = buildTreeHelper(preorder, preStart + leftSize + 1, preEnd,
                                     inorder, rootIndex + 1, inEnd, inorderMap);

        return root;
    }
}

class Submission1 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return buildTreeHelper(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, inorderMap);
    }

    private TreeNode buildTreeHelper(int[] preorder, int preStart, int preEnd,
                                     int[] inorder, int inStart, int inEnd,
                                     Map<Integer, Integer> inorderMap) {
        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }
        int rootVal = preorder[preStart];
        TreeNode root = new TreeNode(rootVal);
        int rootIndex = inorderMap.get(rootVal);
        int leftSize = rootIndex - inStart;
        root.left = buildTreeHelper(preorder, preStart + 1, preStart + leftSize,
                                    inorder, inStart, rootIndex - 1, inorderMap);
        root.right = buildTreeHelper(preorder, preStart + leftSize + 1, preEnd,
                                     inorder, rootIndex + 1, inEnd, inorderMap);
        return root;
    }
}
