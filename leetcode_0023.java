// https://leetcode.com/problems/merge-k-sorted-lists/
/**
 * 题目: 23. Merge k Sorted Lists
 * 类型: Heap/Merge Sort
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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            curr.next = node;
            curr = curr.next;
            if (node.next != null) {
                pq.offer(node.next);
            }
        }
        return dummy.next;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0023 {
    /**
     * 解决 Merge k Sorted Lists 问题
     * 算法思路: 使用最小堆，将所有链表头加入堆中，每次取出最小的节点加入结果
     * 时间复杂度: O(N log k)，空间复杂度: O(k)
     */
    public ListNode solve(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            curr.next = node;
            curr = curr.next;
            if (node.next != null) {
                pq.offer(node.next);
            }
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
        leetcode_0023 solution = new leetcode_0023();

        // 测试用例1: 基本情况
        // 输入: [[1,4,5],[1,3,4],[2,6]]
        // 预期输出: [1,1,2,3,4,4,5,6]
        ListNode[] lists1 = {
            solution.createList(new int[]{1, 4, 5}),
            solution.createList(new int[]{1, 3, 4}),
            solution.createList(new int[]{2, 6})
        };
        ListNode result1 = solution.solve(lists1);
        System.out.println("测试1: " + solution.listToString(result1));

        // 测试用例2: 空数组
        // 输入: []
        // 预期输出: []
        ListNode[] lists2 = {};
        ListNode result2 = solution.solve(lists2);
        System.out.println("测试2: " + solution.listToString(result2));

        // 测试用例3: 包含空链表
        // 输入: [null, [1]]
        // 预期输出: [1]
        ListNode[] lists3 = {null, solution.createList(new int[]{1})};
        ListNode result3 = solution.solve(lists3);
        System.out.println("测试3: " + solution.listToString(result3));

        // 测试用例4: 两个链表
        // 输入: [[1,2,3], [4,5,6]]
        // 预期输出: [1,2,3,4,5,6]
        ListNode[] lists4 = {
            solution.createList(new int[]{1, 2, 3}),
            solution.createList(new int[]{4, 5, 6})
        };
        ListNode result4 = solution.solve(lists4);
        System.out.println("测试4: " + solution.listToString(result4));

        // 测试用例5: 交错值
        // 输入: [[1,3,5,7], [2,4,6,8]]
        // 预期输出: [1,2,3,4,5,6,7,8]
        ListNode[] lists5 = {
            solution.createList(new int[]{1, 3, 5, 7}),
            solution.createList(new int[]{2, 4, 6, 8})
        };
        ListNode result5 = solution.solve(lists5);
        System.out.println("测试5: " + solution.listToString(result5));

        // 测试用例6: 单个链表
        // 输入: [[1,2,3]]
        // 预期输出: [1,2,3]
        ListNode[] lists6 = {solution.createList(new int[]{1, 2, 3})};
        ListNode result6 = solution.solve(lists6);
        System.out.println("测试6: " + solution.listToString(result6));
    }
}