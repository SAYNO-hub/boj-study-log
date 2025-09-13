import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();       // 원래 문자열
        String bomb = br.readLine();    // 폭발 문자열

        Stack<Character> stack = new Stack<>();

        // 문자열을 왼쪽부터 오른쪽으로 순회
        for (char ch : S.toCharArray()) {
            stack.push(ch); // 현재 문자 스택에 추가

            // 스택의 top에서 bomb 길이만큼 가져와서 폭발 문자열과 비교
            if (stack.size() >= bomb.length()) {
                boolean match = true; // 폭발 문자열과 일치하는지 체크

                // 스택 top에서부터 bomb 길이만큼 문자를 비교
                for (int i = 0; i < bomb.length(); i++) {
                    if (stack.get(stack.size() - bomb.length() + i) != bomb.charAt(i)) {
                        match = false; // 하나라도 다르면 폭발 아님
                        break;
                    }
                }

                // 폭발 문자열과 일치하면 pop으로 제거
                if (match) {
                    for (int i = 0; i < bomb.length(); i++) {
                        stack.pop(); // 스택에서 폭발 문자열 제거
                    }
                }
            }
        }

        // 스택에 남아 있는 문자들을 순서대로 결과 문자열로 변환
        StringBuilder result = new StringBuilder();
        for (char c : stack) {
            result.append(c);
        }

        System.out.println(result.length() == 0 ? "FRULA" : result.toString());
    }
}
