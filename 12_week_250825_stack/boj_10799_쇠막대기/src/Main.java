import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        Deque<Character> stack = new ArrayDeque<>();
        int count = 0;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '(') {
                stack.push(ch);
            } else { // ch == ')'
                stack.pop();
                // 직전 문자가 '(' 이면 레이저
                if (line.charAt(i - 1) == '(') {
                    count += stack.size();  // 레이저 -> 스택 크기만큼 조각
                } else {
                    count += 1;             // 막대 끝 -> 조각 +1
                }
            }
        }

        System.out.println(count);
    }
}
