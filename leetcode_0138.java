import java.util.*;

public class leetcode_0138 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        Node head = new Node(7);
        head.next = new Node(13);
        head.next.random = head;
        Node copied = solution.copyRandomList(head);
        System.out.println(copied.val);
    }
}

class Node {
    int val;
    Node next;
    Node random;
    Node(int val) { this.val = val; }
}

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Map<Node, Node> map = new HashMap<>();
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }
        curr = head;
        while (curr != null) {
            map.get(curr).next = map.get(curr.next);
            map.get(curr).random = map.get(curr.random);
            curr = curr.next;
        }
        return map.get(head);
    }
}
