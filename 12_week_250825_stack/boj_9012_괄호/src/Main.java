import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            Deque<Character> stack = new ArrayDeque<>();
            String S = br.readLine();
            String result = "YES";

            for (int i = 0; i < S.length(); i++) {
                char ch = S.charAt(i);
                if (ch == '(') {
                    stack.push(ch);
                } else if (ch == ')') {
                    if (!stack.isEmpty())
                        stack.pop();
                    else {
                        result = "NO";
                        break;
                    }
                }
            }

            if (!stack.isEmpty())
                result = "NO";
            sb.append(result).append("\n");
        }

        System.out.println(sb.toString().trim());
    }
}
