import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();

        System.out.println(countPieces(line));
    }

    private static int countPieces(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int pieces = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                stack.push(ch);
            } else { // ch == ')'
                stack.pop();
                // 직전 문자가 '(' 이면 레이저
                // 레이저 -> 스택 크기만큼 조각
                // 막대 끝 -> 조각 +1
                pieces += (s.charAt(i - 1) == '(') ? stack.size() : 1;

            }
        }
        return pieces;
    }
}
