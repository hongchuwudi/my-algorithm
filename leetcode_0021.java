// https://leetcode.com/problems/merge-two-sorted-lists/
/**
 * 题目: 21. Merge Two Sorted Lists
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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0021 {
    /**
     * 解决 Merge Two Sorted Lists 问题
     * 算法思路: 归并排序思想，用虚拟头节点和双指针合并两个有序链表
     * 时间复杂度: O(m+n)，空间复杂度: O(1)
     */
    public ListNode solve(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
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
        leetcode_0021 solution = new leetcode_0021();

        // 测试用例1: 基本情况
        // 输入: l1 = [1,2,4], l2 = [1,3,4]
        // 预期输出: [1,1,2,3,4,4]
        ListNode l1a = solution.createList(new int[]{1, 2, 4});
        ListNode l1b = solution.createList(new int[]{1, 3, 4});
        ListNode result1 = solution.solve(l1a, l1b);
        System.out.println("测试1: " + solution.listToString(result1));

        // 测试用例2: 一个空链表
        // 输入: l1 = [], l2 = []
        // 预期输出: []
        ListNode l2a = solution.createList(new int[]{});
        ListNode l2b = solution.createList(new int[]{});
        ListNode result2 = solution.solve(l2a, l2b);
        System.out.println("测试2: " + solution.listToString(result2));

        // 测试用例3: 一个空链表
        // 输入: l1 = [], l2 = [0]
        // 预期输出: [0]
        ListNode l3a = solution.createList(new int[]{});
        ListNode l3b = solution.createList(new int[]{0});
        ListNode result3 = solution.solve(l3a, l3b);
        System.out.println("测试3: " + solution.listToString(result3));

        // 测试用例4: 交叉合并
        // 输入: l1 = [1,3,5], l2 = [2,4,6]
        // 预期输出: [1,2,3,4,5,6]
        ListNode l4a = solution.createList(new int[]{1, 3, 5});
        ListNode l4b = solution.createList(new int[]{2, 4, 6});
        ListNode result4 = solution.solve(l4a, l4b);
        System.out.println("测试4: " + solution.listToString(result4));

        // 测试用例5: 相同值
        // 输入: l1 = [1,1,1], l2 = [1,1,1]
        // 预期输出: [1,1,1,1,1,1]
        ListNode l5a = solution.createList(new int[]{1, 1, 1});
        ListNode l5b = solution.createList(new int[]{1, 1, 1});
        ListNode result5 = solution.solve(l5a, l5b);
        System.out.println("测试5: " + solution.listToString(result5));

        // 测试用例6: 单个元素
        // 输入: l1 = [1], l2 = [2]
        // 预期输出: [1,2]
        ListNode l6a = solution.createList(new int[]{1});
        ListNode l6b = solution.createList(new int[]{2});
        ListNode result6 = solution.solve(l6a, l6b);
        System.out.println("测试6: " + solution.listToString(result6));
    }
}