// https://leetcode.com/problems/remove-nth-node-from-end-of-list/
/**
 * 题目: 19. Remove Nth Node From End of List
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0019 {
    /**
     * 解决 Remove Nth Node From End of List 问题
     * 算法思路: 双指针，快指针先走n+1步，然后一起走，找到要删除节点的前一个
     * 时间复杂度: O(L)，空间复杂度: O(1)
     */
    public ListNode solve(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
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
        leetcode_0019 solution = new leetcode_0019();

        // 测试用例1: 基本情况
        // 输入: [1,2,3,4,5], n = 2
        // 预期输出: [1,2,3,5]
        ListNode head1 = solution.createList(new int[]{1, 2, 3, 4, 5});
        ListNode result1 = solution.solve(head1, 2);
        System.out.println("测试1: " + solution.listToString(result1)); // [1 -> 2 -> 3 -> 5]

        // 测试用例2: 删除头节点
        // 输入: [1,2], n = 2
        // 预期输出: [2]
        ListNode head2 = solution.createList(new int[]{1, 2});
        ListNode result2 = solution.solve(head2, 2);
        System.out.println("测试2: " + solution.listToString(result2)); // [2]

        // 测试用例3: 删除尾节点
        // 输入: [1,2,3], n = 1
        // 预期输出: [1,2]
        ListNode head3 = solution.createList(new int[]{1, 2, 3});
        ListNode result3 = solution.solve(head3, 1);
        System.out.println("测试3: " + solution.listToString(result3)); // [1 -> 2]

        // 测试用例4: 单个节点
        // 输入: [1], n = 1
        // 预期输出: []
        ListNode head4 = solution.createList(new int[]{1});
        ListNode result4 = solution.solve(head4, 1);
        System.out.println("测试4: " + solution.listToString(result4)); // []

        // 测试用例5: 两个节点删除第一个
        // 输入: [1,2], n = 1
        // 预期输出: [1]
        ListNode head5 = solution.createList(new int[]{1, 2});
        ListNode result5 = solution.solve(head5, 1);
        System.out.println("测试5: " + solution.listToString(result5)); // [1]

        // 测试用例6: 长链表
        // 输入: [1,2,3,4,5,6,7,8,9,10], n = 4
        // 预期输出: [1,2,3,4,5,6,7,9,10]
        ListNode head6 = solution.createList(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        ListNode result6 = solution.solve(head6, 4);
        System.out.println("测试6: " + solution.listToString(result6)); // [1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 9 -> 10]
    }
}