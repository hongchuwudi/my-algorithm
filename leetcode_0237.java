public class leetcode_0237 {
    public static void main(String[] args) {
        // 构建测试用例
        ListNode head = new ListNode(4);
        head.next = new ListNode(5);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(9);
        
        // 打印删除前的链表
        System.out.print("删除前: ");
        printList(head);
        
        // 删除节点5
        Solution solution = new Solution();
        solution.deleteNode(head.next);
        
        // 打印删除后的链表
        System.out.print("删除后: ");
        printList(head);
    }
    
    static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }
    
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public void deleteNode(ListNode node) {
            node.val = node.next.val;
            node.next = node.next.next;
        }
    }
    
    // 解答
    static class Solution {
        public void deleteNode(ListNode node) {
            // 将下一个节点的值复制到当前节点
            node.val = node.next.val;
            // 跳过下一个节点
            node.next = node.next.next;
        }
    }
}