import java.util.*;

public class leetcode_0071 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: path=\"/home/\"");
        System.out.println(solution.simplifyPath("/home/"));
        
        // 测试用例2: 包含..
        System.out.println("Test 2: path=\"/../\"");
        System.out.println(solution.simplifyPath("/../"));
        
        // 测试用例3: 包含多个斜杠
        System.out.println("Test 3: path=\"/home//foo/\"");
        System.out.println(solution.simplifyPath("/home//foo/"));
        
        // 测试用例4: 复杂路径
        System.out.println("Test 4: path=\"/a/./b/../../c/\"");
        System.out.println(solution.simplifyPath("/a/./b/../../c/"));
        
        // 测试用例5: 根路径
        System.out.println("Test 5: path=\"/\"");
        System.out.println(solution.simplifyPath("/"));
    }
}

class Solution {
    public String simplifyPath(String path) {
        // 使用栈来处理路径
        Deque<String> stack = new ArrayDeque<>();
        String[] components = path.split("/");
        
        for (String component : components) {
            // 跳过空字符串和当前目录
            if (component.isEmpty() || component.equals(".")) {
                continue;
            }
            
            // 处理上级目录
            if (component.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                // 其他情况，将目录入栈
                stack.push(component);
            }
        }
        
        // 构建简化后的路径
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.insert(0, "/" + stack.pop());
        }
        
        // 如果栈为空，返回根路径
        return sb.length() == 0 ? "/" : sb.toString();
    }
}

// 提交答案
class Submission1 {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        String[] components = path.split("/");
        for (String component : components) {
            if (component.isEmpty() || component.equals(".")) {
                continue;
            }
            if (component.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(component);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.insert(0, "/" + stack.pop());
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}