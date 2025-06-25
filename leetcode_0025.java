// https://leetcode.com/problems/reverse-nodes-in-k-group/
/**
 * 题目: 25. Reverse Nodes in k-Group
 * 类型: Linked List
 */

import java.util.*;
import java.io.*;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevGroup = dummy;
        while (true) {
            ListNode kth = getKth(prevGroup, k);
            if (kth == null) break;
            ListNode nextGroup = kth.next;
            ListNode prev = kth.next;
            ListNode curr = prevGroup.next;
            while (curr != nextGroup) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            ListNode last = prevGroup.next;
            prevGroup.next = kth;
            prevGroup = last;
        }
        return dummy.next;
    }

    private ListNode getKth(ListNode node, int k) {
        for (int i = 0; i < k; i++) {
            if (node == null) return null;
            node = node.next;
        }
        return node;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0025 {
    /**
     * 解决 Reverse Nodes in k-Group 问题
     * 算法思路: 先找到k个节点的末尾，然后反转这k个节点，逐组处理
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public ListNode solve(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevGroup = dummy;
        while (true) {
            ListNode kth = getKth(prevGroup, k);
            if (kth == null) break;
            ListNode nextGroup = kth.next;
            ListNode prev = kth.next;
            ListNode curr = prevGroup.next;
            while (curr != nextGroup) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            ListNode last = prevGroup.next;
            prevGroup.next = kth;
            prevGroup = last;
        }
        return dummy.next;
    }

    private ListNode getKth(ListNode node, int k) {
        for (int i = 0; i < k; i++) {
            if (node == null) return null;
            node = node.next;
        }
        return node;
    }

    private ListNode createList(int[] arr) {
        if (arr == null || arr.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int val : arr) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    private String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(" -> ");
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        leetcode_0025 solution = new leetcode_0025();

        // 测试用例1: 基本情况
        // 输入: [1,2,3,4,5], k = 2
        // 预期输出: [2,1,4,3,5]
        ListNode head1 = solution.createList(new int[]{1, 2, 3, 4, 5});
        ListNode result1 = solution.solve(head1, 2);
        System.out.println("测试1: " + solution.listToString(result1));

        // 测试用例2: k = 3
        // 输入: [1,2,3,4,5], k = 3
        // 预期输出: [3,2,1,4,5]
        ListNode head2 = solution.createList(new int[]{1, 2, 3, 4, 5});
        ListNode result2 = solution.solve(head2, 3);
        System.out.println("测试2: " + solution.listToString(result2));

        // 测试用例3: k等于链表长度
        // 输入: [1,2,3,4], k = 4
        // 预期输出: [4,3,2,1]
        ListNode head3 = solution.createList(new int[]{1, 2, 3, 4});
        ListNode result3 = solution.solve(head3, 4);
        System.out.println("测试3: " + solution.listToString(result3));

        // 测试用例4: k = 1
        // 输入: [1,2,3], k = 1
        // 预期输出: [1,2,3]
        ListNode head4 = solution.createList(new int[]{1, 2, 3});
        ListNode result4 = solution.solve(head4, 1);
        System.out.println("测试4: " + solution.listToString(result4));

        // 测试用例5: 不足k个
        // 输入: [1,2], k = 3
        // 预期输出: [1,2]
        ListNode head5 = solution.createList(new int[]{1, 2});
        ListNode result5 = solution.solve(head5, 3);
        System.out.println("测试5: " + solution.listToString(result5));

        // 测试用例6: 六个节点k=2
        // 输入: [1,2,3,4,5,6], k = 2
        // 预期输出: [2,1,4,3,6,5]
        ListNode head6 = solution.createList(new int[]{1, 2, 3, 4, 5, 6});
        ListNode result6 = solution.solve(head6, 2);
        System.out.println("测试6: " + solution.listToString(result6));
    }
}