import java.util.*;

public class leetcode_0086 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        ListNode head1 = createList(new int[]{1, 4, 3, 2, 5, 2});
        System.out.println("Test 1: [1, 4, 3, 2, 5, 2], x=3");
        printList(solution.partition(head1, 3));
        
        // 测试用例2: 所有元素小于x
        ListNode head2 = createList(new int[]{1, 2, 2});
        System.out.println("Test 2: [1, 2, 2], x=3");
        printList(solution.partition(head2, 3));
        
        // 测试用例3: 所有元素大于等于x
        ListNode head3 = createList(new int[]{4, 5, 6});
        System.out.println("Test 3: [4, 5, 6], x=3");
        printList(solution.partition(head3, 3));
        
        // 测试用例4: 单个节点
        ListNode head4 = createList(new int[]{1});
        System.out.println("Test 4: [1], x=0");
        printList(solution.partition(head4, 0));
        
        // 测试用例5: 空链表
        ListNode head5 = null;
        System.out.println("Test 5: [], x=5");
        printList(solution.partition(head5, 5));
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
    public ListNode partition(ListNode head, int x) {
        // 创建两个虚拟头节点，分别用于存储小于x和大于等于x的节点
        ListNode dummy1 = new ListNode(0);
        ListNode dummy2 = new ListNode(0);
        ListNode current1 = dummy1;
        ListNode current2 = dummy2;
        
        while (head != null) {
            if (head.val < x) {
                current1.next = head;
                current1 = current1.next;
            } else {
                current2.next = head;
                current2 = current2.next;
            }
            head = head.next;
        }
        
        // 连接两个链表
        current1.next = dummy2.next;
        current2.next = null; // 防止循环
        
        return dummy1.next;
    }
}

// 提交答案
class Submission1 {
    public ListNode partition(ListNode head, int x) {
        ListNode dummy1 = new ListNode(0);
        ListNode dummy2 = new ListNode(0);
        ListNode current1 = dummy1;
        ListNode current2 = dummy2;
        while (head != null) {
            if (head.val < x) {
                current1.next = head;
                current1 = current1.next;
            } else {
                current2.next = head;
                current2 = current2.next;
            }
            head = head.next;
        }
        current1.next = dummy2.next;
        current2.next = null;
        return dummy1.next;
    }
}