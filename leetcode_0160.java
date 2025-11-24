public class leetcode_0160 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 有交点
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);
        
        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;
        
        ListNode headB = new ListNode(5);
        headB.next = new ListNode(0);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;
        
        System.out.println("测试用例1: 有交点");
        ListNode result1 = solution.getIntersectionNode(headA, headB);
        System.out.println("交点值: " + (result1 != null ? result1.val : "null"));
        System.out.println();
        
        // 测试用例2: 无交点
        ListNode headC = new ListNode(2);
        headC.next = new ListNode(6);
        headC.next.next = new ListNode(4);
        
        ListNode headD = new ListNode(1);
        headD.next = new ListNode(5);
        
        System.out.println("测试用例2: 无交点");
        ListNode result2 = solution.getIntersectionNode(headC, headD);
        System.out.println("交点值: " + (result2 != null ? result2.val : "null"));
        System.out.println();
        
        // 测试用例3: 一个链表为空
        System.out.println("测试用例3: 一个链表为空");
        ListNode result3 = solution.getIntersectionNode(null, headA);
        System.out.println("交点值: " + (result3 != null ? result3.val : "null"));
    }
    
    // 提交代码
    static class Submission1 {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            if (headA == null || headB == null) return null;
            
            ListNode a = headA, b = headB;
            while (a != b) {
                a = a == null ? headB : a.next;
                b = b == null ? headA : b.next;
            }
            return a;
        }
    }
    
    // 解答
    static class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            if (headA == null || headB == null) return null;
            
            ListNode a = headA, b = headB;
            
            // 当a和b不相等时继续循环
            while (a != b) {
                // 如果a到达末尾，指向headB；否则移动到下一个节点
                a = a == null ? headB : a.next;
                // 如果b到达末尾，指向headA；否则移动到下一个节点
                b = b == null ? headA : b.next;
            }
            
            // 当a和b相等时，返回该节点（交点或null）
            return a;
        }
    }
    
    // 链表节点
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }
}