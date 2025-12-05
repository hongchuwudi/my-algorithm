import java.util.HashMap;
import java.util.Map;

public class leetcode_0208 {
    public static void main(String[] args) {
        Trie trie = new Trie();
        
        // 测试用例
        trie.insert("apple");
        System.out.println("插入: apple");
        System.out.println("搜索 apple: " + trie.search("apple"));
        System.out.println("搜索 app: " + trie.search("app"));
        System.out.println("前缀查询 app: " + trie.startsWith("app"));
        trie.insert("app");
        System.out.println("插入: app");
        System.out.println("搜索 app: " + trie.search("app"));
    }
    
    // 提交代码
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }
    
    static class Submission1 {
        static class Trie {
            private TrieNode root;
            
            public Trie() {
                root = new TrieNode();
            }
            
            public void insert(String word) {
                TrieNode node = root;
                for (char c : word.toCharArray()) {
                    if (!node.children.containsKey(c)) {
                        node.children.put(c, new TrieNode());
                    }
                    node = node.children.get(c);
                }
                node.isEnd = true;
            }
            
            public boolean search(String word) {
                TrieNode node = searchPrefix(word);
                return node != null && node.isEnd;
            }
            
            public boolean startsWith(String prefix) {
                return searchPrefix(prefix) != null;
            }
            
            private TrieNode searchPrefix(String prefix) {
                TrieNode node = root;
                for (char c : prefix.toCharArray()) {
                    if (!node.children.containsKey(c)) return null;
                    node = node.children.get(c);
                }
                return node;
            }
        }
    }
    
    // 解答
    static class Trie {
        private TrieNode root;
        
        public Trie() {
            root = new TrieNode();
        }
        
        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                if (!node.children.containsKey(c)) {
                    node.children.put(c, new TrieNode());
                }
                node = node.children.get(c);
            }
            node.isEnd = true;
        }
        
        public boolean search(String word) {
            TrieNode node = searchPrefix(word);
            return node != null && node.isEnd;
        }
        
        public boolean startsWith(String prefix) {
            return searchPrefix(prefix) != null;
        }
        
        private TrieNode searchPrefix(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                if (!node.children.containsKey(c)) return null;
                node = node.children.get(c);
            }
            return node;
        }
    }
}