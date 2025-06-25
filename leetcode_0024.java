// https://leetcode.com/problems/swap-nodes-in-pairs/
/**
 * 题目: 24. Swap Nodes in Pairs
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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0024 {
    /**
     * 解决 Swap Nodes in Pairs 问题
     * 算法思路: 使用虚拟头节点，每次交换相邻的两个节点
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public ListNode solve(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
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
        leetcode_0024 solution = new leetcode_0024();

        // 测试用例1: 基本情况
        // 输入: [1,2,3,4]
        // 预期输出: [2,1,4,3]
        ListNode head1 = solution.createList(new int[]{1, 2, 3, 4});
        ListNode result1 = solution.solve(head1);
        System.out.println("测试1: " + solution.listToString(result1));

        // 测试用例2: 奇数个节点
        // 输入: [1,2,3]
        // 预期输出: [2,1,3]
        ListNode head2 = solution.createList(new int[]{1, 2, 3});
        ListNode result2 = solution.solve(head2);
        System.out.println("测试2: " + solution.listToString(result2));

        // 测试用例3: 两个节点
        // 输入: [1,2]
        // 预期输出: [2,1]
        ListNode head3 = solution.createList(new int[]{1, 2});
        ListNode result3 = solution.solve(head3);
        System.out.println("测试3: " + solution.listToString(result3));

        // 测试用例4: 单个节点
        // 输入: [1]
        // 预期输出: [1]
        ListNode head4 = solution.createList(new int[]{1});
        ListNode result4 = solution.solve(head4);
        System.out.println("测试4: " + solution.listToString(result4));

        // 测试用例5: 空链表
        // 输入: []
        // 预期输出: []
        ListNode head5 = solution.createList(new int[]{});
        ListNode result5 = solution.solve(head5);
        System.out.println("测试5: " + solution.listToString(result5));

        // 测试用例6: 六个节点
        // 输入: [1,2,3,4,5,6]
        // 预期输出: [2,1,4,3,6,5]
        ListNode head6 = solution.createList(new int[]{1, 2, 3, 4, 5, 6});
        ListNode result6 = solution.solve(head6);
        System.out.println("测试6: " + solution.listToString(result6));
    }
}