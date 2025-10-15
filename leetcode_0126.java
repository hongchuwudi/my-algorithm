import java.util.*;

public class leetcode_0126 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        List<String> wordList = Arrays.asList("hot","dot","dog","lot","log","cog");
        System.out.println(solution.findLadders("hit", "cog", wordList));
    }
}

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return result;
        
        Map<String, List<String>> graph = new HashMap<>();
        Set<String> visited = new HashSet<>();
        Set<String> toVisit = new HashSet<>();
        toVisit.add(beginWord);
        boolean found = false;
        
        while (!toVisit.isEmpty() && !found) {
            visited.addAll(toVisit);
            Set<String> nextLevel = new HashSet<>();
            for (String word : toVisit) {
                graph.put(word, new ArrayList<>());
                for (int i = 0; i < word.length(); i++) {
                    char[] chars = word.toCharArray();
                    for (char c = 'a'; c <= 'z'; c++) {
                        chars[i] = c;
                        String next = new String(chars);
                        if (wordSet.contains(next) && !visited.contains(next)) {
                            graph.get(word).add(next);
                            nextLevel.add(next);
                            if (next.equals(endWord)) found = true;
                        }
                    }
                }
            }
            toVisit = nextLevel;
        }
        
        List<String> path = new ArrayList<>();
        path.add(beginWord);
        dfs(beginWord, endWord, graph, path, result);
        return result;
    }
    
    private void dfs(String word, String endWord, Map<String, List<String>> graph, 
                     List<String> path, List<List<String>> result) {
        if (word.equals(endWord)) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (!graph.containsKey(word)) return;
        for (String next : graph.get(word)) {
            path.add(next);
            dfs(next, endWord, graph, path, result);
            path.remove(path.size() - 1);
        }
    }
}
