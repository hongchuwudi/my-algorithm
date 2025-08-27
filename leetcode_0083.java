import java.util.*;

public class leetcode_0083 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        ListNode head1 = createList(new int[]{1, 1, 2});
        System.out.println("Test 1: [1, 1, 2]");
        printList(solution.deleteDuplicates(head1));
        
        // 测试用例2: 多个重复
        ListNode head2 = createList(new int[]{1, 1, 2, 3, 3});
        System.out.println("Test 2: [1, 1, 2, 3, 3]");
        printList(solution.deleteDuplicates(head2));
        
        // 测试用例3: 无重复
        ListNode head3 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 3: [1, 2, 3, 4, 5]");
        printList(solution.deleteDuplicates(head3));
        
        // 测试用例4: 单个节点
        ListNode head4 = createList(new int[]{1});
        System.out.println("Test 4: [1]");
        printList(solution.deleteDuplicates(head4));
        
        // 测试用例5: 空链表
        ListNode head5 = null;
        System.out.println("Test 5: []");
        printList(solution.deleteDuplicates(head5));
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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        
        ListNode current = head;
        
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                // 跳过重复节点
                current.next = current.next.next;
            } else {
                // 没有重复，继续前进
                current = current.next;
            }
        }
        
        return head;
    }
}

// 提交答案
class Submission1 {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
}