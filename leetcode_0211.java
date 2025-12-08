import java.util.HashMap;
import java.util.Map;

public class leetcode_0211 {
    public static void main(String[] args) {
        WordDictionary wordDictionary = new WordDictionary();
        
        // 测试用例
        wordDictionary.addWord("bad");
        wordDictionary.addWord("dad");
        wordDictionary.addWord("mad");
        
        System.out.println("添加单词: bad, dad, mad");
        System.out.println("搜索 bad: " + wordDictionary.search("bad"));
        System.out.println("搜索 pad: " + wordDictionary.search("pad"));
        System.out.println("搜索 .ad: " + wordDictionary.search(".ad"));
        System.out.println("搜索 b..: " + wordDictionary.search("b.."));
    }
    
    // 提交代码
    static class WordDictionary {
        private TrieNode root;
        
        public WordDictionary() {
            root = new TrieNode();
        }
        
        public void addWord(String word) {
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
            return searchInNode(word, 0, root);
        }
        
        private boolean searchInNode(String word, int index, TrieNode node) {
            if (index == word.length()) return node.isEnd;
            
            char c = word.charAt(index);
            if (c == '.') {
                for (TrieNode child : node.children.values()) {
                    if (searchInNode(word, index + 1, child)) return true;
                }
                return false;
            } else {
                if (!node.children.containsKey(c)) return false;
                return searchInNode(word, index + 1, node.children.get(c));
            }
        }
    }
    
    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
    }
    
    // 解答
    static class Solution {
        // 与提交代码相同，使用字典树结构实现
    }
}