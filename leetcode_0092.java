import java.util.*;

public class leetcode_0092 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        ListNode head1 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 1: [1, 2, 3, 4, 5], left=2, right=4");
        printList(solution.reverseBetween(head1, 2, 4));
        
        // 测试用例2: 反转整个链表
        ListNode head2 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 2: [1, 2, 3, 4, 5], left=1, right=5");
        printList(solution.reverseBetween(head2, 1, 5));
        
        // 测试用例3: 单个节点
        ListNode head3 = createList(new int[]{5});
        System.out.println("Test 3: [5], left=1, right=1");
        printList(solution.reverseBetween(head3, 1, 1));
        
        // 测试用例4: 反转前两个节点
        ListNode head4 = createList(new int[]{1, 2, 3});
        System.out.println("Test 4: [1, 2, 3], left=1, right=2");
        printList(solution.reverseBetween(head4, 1, 2));
        
        // 测试用例5: 反转后两个节点
        ListNode head5 = createList(new int[]{1, 2, 3, 4});
        System.out.println("Test 5: [1, 2, 3, 4], left=3, right=4");
        printList(solution.reverseBetween(head5, 3, 4));
    }
    
    private static ListNode createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }
    
    private static void printList(ListNode head) {
        if (head == null) {
            System.out.println("[]");
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) {
                sb.append(", ");
            }
            head = head.next;
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        
        // 移动到left的前一个节点
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }
        
        ListNode current = prev.next;
        ListNode next;
        
        // 反转从left到right的节点
        for (int i = 0; i < right - left; i++) {
            next = current.next;
            current.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        
        return dummy.next;
    }
}

// 提交答案
class Submission1 {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }
        ListNode current = prev.next;
        ListNode next;
        for (int i = 0; i < right - left; i++) {
            next = current.next;
            current.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        return dummy.next;
    }
}