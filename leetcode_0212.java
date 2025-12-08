import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class leetcode_0212 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        char[][] board1 = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        String[] words1 = {"oath", "pea", "eat", "rain"};
        System.out.println("输入: board = [['o','a','a','n'],['e','t','a','e'],['i','h','k','r'],['i','f','l','v']], words = [\"oath\", \"pea\", \"eat\", \"rain\"]");
        System.out.println("输出: " + solution.findWords(board1, words1));
        System.out.println();
        
        // 测试用例2: 空网格
        char[][] board2 = {};
        String[] words2 = {"a"};
        System.out.println("输入: board = [], words = [\"a\"]");
        System.out.println("输出: " + solution.findWords(board2, words2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> findWords(char[][] board, String[] words) {
            TrieNode root = buildTrie(words);
            Set<String> result = new HashSet<>();
            
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    dfs(board, i, j, root, result);
                }
            }
            
            return new ArrayList<>(result);
        }
        
        private TrieNode buildTrie(String[] words) {
            TrieNode root = new TrieNode();
            for (String word : words) {
                TrieNode node = root;
                for (char c : word.toCharArray()) {
                    if (node.children[c - 'a'] == null) {
                        node.children[c - 'a'] = new TrieNode();
                    }
                    node = node.children[c - 'a'];
                }
                node.word = word;
            }
            return root;
        }
        
        private void dfs(char[][] board, int i, int j, TrieNode node, Set<String> result) {
            char c = board[i][j];
            if (c == '#' || node.children[c - 'a'] == null) return;
            
            node = node.children[c - 'a'];
            if (node.word != null) result.add(node.word);
            
            board[i][j] = '#';
            if (i > 0) dfs(board, i - 1, j, node, result);
            if (i < board.length - 1) dfs(board, i + 1, j, node, result);
            if (j > 0) dfs(board, i, j - 1, node, result);
            if (j < board[0].length - 1) dfs(board, i, j + 1, node, result);
            board[i][j] = c;
        }
    }
    
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }
    
    // 解答
    static class Solution {
        public List<String> findWords(char[][] board, String[] words) {
            TrieNode root = buildTrie(words);
            Set<String> result = new HashSet<>();
            
            // 遍历网格的每个位置
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    dfs(board, i, j, root, result);
                }
            }
            
            return new ArrayList<>(result);
        }
        
        // 构建字典树
        private TrieNode buildTrie(String[] words) {
            TrieNode root = new TrieNode();
            for (String word : words) {
                TrieNode node = root;
                for (char c : word.toCharArray()) {
                    if (node.children[c - 'a'] == null) {
                        node.children[c - 'a'] = new TrieNode();
                    }
                    node = node.children[c - 'a'];
                }
                node.word = word;
            }
            return root;
        }
        
        // 深度优先搜索
        private void dfs(char[][] board, int i, int j, TrieNode node, Set<String> result) {
            char c = board[i][j];
            if (c == '#' || node.children[c - 'a'] == null) return;
            
            node = node.children[c - 'a'];
            if (node.word != null) result.add(node.word);
            
            // 标记已访问
            board[i][j] = '#';
            // 四个方向搜索
            if (i > 0) dfs(board, i - 1, j, node, result);
            if (i < board.length - 1) dfs(board, i + 1, j, node, result);
            if (j > 0) dfs(board, i, j - 1, node, result);
            if (j < board[0].length - 1) dfs(board, i, j + 1, node, result);
            // 恢复原字符
            board[i][j] = c;
        }
    }
}