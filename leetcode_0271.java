import java.util.ArrayList;
import java.util.List;

public class leetcode_0271 {
    public static void main(String[] args) {
        Codec codec = new Codec();
        
        // 测试用例1: 基本情况
        List<String> strs1 = List.of("Hello", "World");
        System.out.println("输入: [\"Hello\", \"World\"]");
        String encoded1 = codec.encode(strs1);
        System.out.println("编码后: " + encoded1);
        List<String> decoded1 = codec.decode(encoded1);
        System.out.println("解码后: " + decoded1);
        System.out.println();
        
        // 测试用例2: 包含空字符串
        List<String> strs2 = List.of("", "a", "");
        System.out.println("输入: [\"\", \"a\", \"]");
        String encoded2 = codec.encode(strs2);
        System.out.println("编码后: " + encoded2);
        List<String> decoded2 = codec.decode(encoded2);
        System.out.println("解码后: " + decoded2);
    }
    
    // 提交代码
    static class Submission1 {
        static class Codec {
            public String encode(List<String> strs) {
                StringBuilder sb = new StringBuilder();
                for (String s : strs) {
                    sb.append(s.length()).append("#").append(s);
                }
                return sb.toString();
            }
            
            public List<String> decode(String s) {
                List<String> result = new ArrayList<>();
                int i = 0;
                while (i < s.length()) {
                    int j = s.indexOf('#', i);
                    int length = Integer.parseInt(s.substring(i, j));
                    result.add(s.substring(j + 1, j + 1 + length));
                    i = j + 1 + length;
                }
                return result;
            }
        }
    }
    
    // 解答
    static class Codec {
        // 编码方法：使用长度+#作为分隔符
        public String encode(List<String> strs) {
            StringBuilder sb = new StringBuilder();
            for (String s : strs) {
                sb.append(s.length()).append("#").append(s);
            }
            return sb.toString();
        }
        
        // 解码方法：根据长度信息提取字符串
        public List<String> decode(String s) {
            List<String> result = new ArrayList<>();
            int i = 0;
            while (i < s.length()) {
                // 找到#的位置，提取长度
                int j = s.indexOf('#', i);
                int length = Integer.parseInt(s.substring(i, j));
                // 提取对应长度的字符串
                result.add(s.substring(j + 1, j + 1 + length));
                // 更新索引
                i = j + 1 + length;
            }
            return result;
        }
    }
}