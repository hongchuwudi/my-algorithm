import java.util.*;

public class leetcode_0061 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        ListNode head1 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 1: [1,2,3,4,5], k=2");
        printList(solution.rotateRight(head1, 2));
        
        // 测试用例2: 旋转长度等于链表长度
        ListNode head2 = createList(new int[]{0, 1, 2});
        System.out.println("Test 2: [0,1,2], k=4");
        printList(solution.rotateRight(head2, 4));
        
        // 测试用例3: 空链表
        ListNode head3 = null;
        System.out.println("Test 3: [], k=0");
        printList(solution.rotateRight(head3, 0));
        
        // 测试用例4: 单节点
        ListNode head4 = createList(new int[]{1});
        System.out.println("Test 4: [1], k=1");
        printList(solution.rotateRight(head4, 1));
        
        // 测试用例5: 旋转长度为0
        ListNode head5 = createList(new int[]{1, 2, 3});
        System.out.println("Test 5: [1,2,3], k=0");
        printList(solution.rotateRight(head5, 0));
    }
    
    private static ListNode createList(int[] nums) {
        if (nums.length == 0) return null;
        ListNode head = new ListNode(nums[0]);
        ListNode current = head;
        for (int i = 1; i < nums.length; i++) {
            current.next = new ListNode(nums[i]);
            current = current.next;
        }
        return head;
    }
    
    private static void printList(ListNode head) {
        ListNode current = head;
        System.out.print("[");
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) System.out.print(",");
            current = current.next;
        }
        System.out.println("]");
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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        
        // 计算链表长度
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        
        // 计算实际需要旋转的次数
        k = k % length;
        if (k == 0) {
            return head;
        }
        
        // 找到新的尾节点（长度 - k - 1）
        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }
        
        // 找到新的头节点
        ListNode newHead = newTail.next;
        
        // 连接成环，再断开
        tail.next = head;
        newTail.next = null;
        
        return newHead;
    }
}

// 提交答案
class Submission1 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        k = k % length;
        if (k == 0) {
            return head;
        }
        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        tail.next = head;
        newTail.next = null;
        return newHead;
    }
}