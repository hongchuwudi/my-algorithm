// https://leetcode.com/problems/add-two-numbers/
/**
 * 题目: 2. Add Two Numbers
 * 类型: Linked List
 */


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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }
        return dummy.next;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0002 {
    /**
     * 解决 Add Two Numbers 问题
     * 算法思路: 模拟链表数字相加，使用进位符逐位相加
     * 时间复杂度: O(max(m,n))，空间复杂度: O(max(m,n))
     */
    public ListNode solve(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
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
        leetcode_0002 solution = new leetcode_0002();

        // 测试用例1: 基本情况 (342 + 465 = 807)
        // 输入: l1 = [2,4,3], l2 = [5,6,4]
        // 预期输出: [7,0,8]
        int[] arr1a = {2, 4, 3};
        int[] arr1b = {5, 6, 4};
        ListNode l1a = solution.createList(arr1a);
        ListNode l1b = solution.createList(arr1b);
        ListNode result1 = solution.solve(l1a, l1b);
        System.out.println("测试1: " + solution.listToString(result1)); // [7 -> 0 -> 8]

        // 测试用例2: 有进位 (999 + 1 = 1000)
        // 输入: l1 = [9,9,9], l2 = [1]
        // 预期输出: [0,0,0,1]
        int[] arr2a = {9, 9, 9};
        int[] arr2b = {1};
        ListNode l2a = solution.createList(arr2a);
        ListNode l2b = solution.createList(arr2b);
        ListNode result2 = solution.solve(l2a, l2b);
        System.out.println("测试2: " + solution.listToString(result2)); // [0 -> 0 -> 0 -> 1]

        // 测试用例3: 简单相加 (0 + 0 = 0)
        // 输入: l1 = [0], l2 = [0]
        // 预期输出: [0]
        int[] arr3a = {0};
        int[] arr3b = {0};
        ListNode l3a = solution.createList(arr3a);
        ListNode l3b = solution.createList(arr3b);
        ListNode result3 = solution.solve(l3a, l3b);
        System.out.println("测试3: " + solution.listToString(result3)); // [0]

        // 测试用例4: 不同长度 (123 + 456 = 579)
        // 输入: l1 = [1,2,3], l2 = [4,5,6]
        // 预期输出: [5,7,9]
        int[] arr4a = {1, 2, 3};
        int[] arr4b = {4, 5, 6};
        ListNode l4a = solution.createList(arr4a);
        ListNode l4b = solution.createList(arr4b);
        ListNode result4 = solution.solve(l4a, l4b);
        System.out.println("测试4: " + solution.listToString(result4)); // [5 -> 7 -> 9]

        // 测试用例5: 大数相加 (9999999 + 1 = 10000000)
        // 输入: l1 = [9,9,9,9,9,9,9], l2 = [1]
        // 预期输出: [0,0,0,0,0,0,0,1]
        int[] arr5a = {9, 9, 9, 9, 9, 9, 9};
        int[] arr5b = {1};
        ListNode l5a = solution.createList(arr5a);
        ListNode l5b = solution.createList(arr5b);
        ListNode result5 = solution.solve(l5a, l5b);
        System.out.println("测试5: " + solution.listToString(result5)); // [0 -> 0 -> 0 -> 0 -> 0 -> 0 -> 0 -> 1]
    }
}