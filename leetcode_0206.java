public class leetcode_0206 {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        System.out.print("输入: ");
        printList(head1);
        ListNode result1 = solution.reverseList(head1);
        System.out.print("输出: ");
        printList(result1);
        System.out.println();
        
        // 测试用例2: 两个节点
        ListNode head2 = new ListNode(1, new ListNode(2));
        System.out.print("输入: ");
        printList(head2);
        ListNode result2 = solution.reverseList(head2);
        System.out.print("输出: ");
        printList(result2);
        System.out.println();
        
        // 测试用例3: 空链表
        ListNode head3 = null;
        System.out.print("输入: ");
        printList(head3);
        ListNode result3 = solution.reverseList(head3);
        System.out.print("输出: ");
        printList(result3);
    }
    
    private static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder();
        ListNode curr = head;
        sb.append("[");
        while (curr != null) {
            sb.append(curr.val);
            if (curr.next != null) sb.append(" -> ");
            curr = curr.next;
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
    
    // 提交代码
    static class Submission1 {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null;
            ListNode curr = head;
            while (curr != null) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            return prev;
        }
    }
    
    // 解答
    static class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null;
            ListNode curr = head;
            
            // 迭代反转
            while (curr != null) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            
            return prev;
        }
    }
}