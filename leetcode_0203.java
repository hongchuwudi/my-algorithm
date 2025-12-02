public class leetcode_0203 {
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
        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(6, new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6))))));
        System.out.print("输入: ");
        printList(head1);
        ListNode result1 = solution.removeElements(head1, 6);
        System.out.print("输出: ");
        printList(result1);
        System.out.println();
        
        // 测试用例2: 全是要删除的
        ListNode head2 = new ListNode(7, new ListNode(7, new ListNode(7, new ListNode(7))));
        System.out.print("输入: ");
        printList(head2);
        ListNode result2 = solution.removeElements(head2, 7);
        System.out.print("输出: ");
        printList(result2);
        System.out.println();
        
        // 测试用例3: 空链表
        ListNode head3 = null;
        System.out.print("输入: ");
        printList(head3);
        ListNode result3 = solution.removeElements(head3, 1);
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
        public ListNode removeElements(ListNode head, int val) {
            ListNode dummy = new ListNode(0, head);
            ListNode prev = dummy;
            while (prev.next != null) {
                if (prev.next.val == val) prev.next = prev.next.next;
                else prev = prev.next;
            }
            return dummy.next;
        }
    }
    
    // 解答
    static class Solution {
        public ListNode removeElements(ListNode head, int val) {
            // 创建虚拟头节点简化操作
            ListNode dummy = new ListNode(0, head);
            ListNode prev = dummy;
            
            while (prev.next != null) {
                if (prev.next.val == val) prev.next = prev.next.next;
                else prev = prev.next;
            }
            
            return dummy.next;
        }
    }
}