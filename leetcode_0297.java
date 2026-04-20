import java.util.LinkedList;
import java.util.Queue;

public class leetcode_0297 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);
        
        Codec codec = new Codec();
        String serialized = codec.serialize(root);
        System.out.println("序列化结果: " + serialized);
        TreeNode deserialized = codec.deserialize(serialized);
        System.out.println("反序列化后，根节点值: " + deserialized.val);
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        static class Codec {
            public String serialize(TreeNode root) {
                StringBuilder sb = new StringBuilder();
                serialize(root, sb);
                return sb.toString();
            }
            
            private void serialize(TreeNode root, StringBuilder sb) {
                if (root == null) {
                    sb.append("#").append(",");
                    return;
                }
                sb.append(root.val).append(",");
                serialize(root.left, sb);
                serialize(root.right, sb);
            }
            
            public TreeNode deserialize(String data) {
                Queue<String> queue = new LinkedList<>();
                for (String s : data.split(",")) {
                    queue.offer(s);
                }
                return deserialize(queue);
            }
            
            private TreeNode deserialize(Queue<String> queue) {
                String s = queue.poll();
                if (s.equals("#")) return null;
                TreeNode root = new TreeNode(Integer.parseInt(s));
                root.left = deserialize(queue);
                root.right = deserialize(queue);
                return root;
            }
        }
    }
    
    // 解答
    static class Codec {
        // 序列化：前序遍历
        public String serialize(TreeNode root) {
            StringBuilder sb = new StringBuilder();
            serialize(root, sb);
            return sb.toString();
        }
        
        private void serialize(TreeNode root, StringBuilder sb) {
            if (root == null) {
                sb.append("#").append(",");
                return;
            }
            sb.append(root.val).append(",");
            serialize(root.left, sb);
            serialize(root.right, sb);
        }
        
        // 反序列化：使用队列
        public TreeNode deserialize(String data) {
            Queue<String> queue = new LinkedList<>();
            for (String s : data.split(",")) {
                queue.offer(s);
            }
            return deserialize(queue);
        }
        
        private TreeNode deserialize(Queue<String> queue) {
            String s = queue.poll();
            if (s.equals("#")) return null;
            TreeNode root = new TreeNode(Integer.parseInt(s));
            root.left = deserialize(queue);
            root.right = deserialize(queue);
            return root;
        }
    }
}