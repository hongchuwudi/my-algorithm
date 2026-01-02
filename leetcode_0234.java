public class leetcode_0234 {
    public static void main(String[] args) {
        // 测试用例1: 回文链表
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(2);
        head1.next.next.next = new ListNode(1);
        
        Solution solution = new Solution();
        System.out.println("输入: [1, 2, 2, 1]");
        System.out.println("输出: " + solution.isPalindrome(head1));
        System.out.println();
        
        // 测试用例2: 非回文链表
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        System.out.println("输入: [1, 2]");
        System.out.println("输出: " + solution.isPalindrome(head2));
        System.out.println();
        
        // 测试用例3: 空链表
        System.out.println("输入: []");
        System.out.println("输出: " + solution.isPalindrome(null));
    }
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isPalindrome(ListNode head) {
            if (head == null || head.next == null) return true;
            
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            
            ListNode secondHalf = reverse(slow);
            ListNode firstHalf = head;
            
            while (secondHalf != null) {
                if (firstHalf.val != secondHalf.val) return false;
                firstHalf = firstHalf.next;
                secondHalf = secondHalf.next;
            }
            
            return true;
        }
        
        private ListNode reverse(ListNode head) {
            ListNode prev = null, curr = head;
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
        public boolean isPalindrome(ListNode head) {
            if (head == null || head.next == null) return true;
            
            // 找到链表的中点
            ListNode slow = head, fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            
            // 反转后半部分链表
            ListNode secondHalf = reverse(slow);
            ListNode firstHalf = head;
            
            // 比较前半部分和后半部分
            while (secondHalf != null) {
                if (firstHalf.val != secondHalf.val) return false;
                firstHalf = firstHalf.next;
                secondHalf = secondHalf.next;
            }
            
            return true;
        }
        
        private ListNode reverse(ListNode head) {
            ListNode prev = null, curr = head;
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