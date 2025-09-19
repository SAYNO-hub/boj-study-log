import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        String number = br.readLine();
        Stack<Character> stack = new Stack<>();
        int removed = 0;

        // 각 자리 숫자를 순회하면서 스택을 유지
        for (char digit : number.toCharArray()) {
            // 현재 숫자가 스택 top보다 크면 pop하여 더 큰 수 유지
            while (!stack.isEmpty() && removed < K && stack.peek() < digit) {
                stack.pop();
                removed++;
            }
            stack.push(digit);
        }

        // 아직 K개를 다 지우지 못했으면 뒤에서 추가로 제거
        while (removed < K) {
            stack.pop();
            removed++;
        }

        // 스택에는 bottom -> top 순서로 최종 자리들이 남아있다.
        // 스택 내부의 저장 순서(= 배열처럼 index 0부터)를 그대로 읽음.
        StringBuilder sb = new StringBuilder(stack.size());
        for (char c : stack) {
            sb.append(c);
        }
        System.out.println(sb);

        /* 다른 방법 1 : sb.reverse() - 역순으로 쌓고 마지막에 뒤집기
            StringBuilder sb = new StringBuilder();
            while (!stack.isEmpty()) {
                sb.append(stack.pop());
            }
            sb.reverse(); // 전체 문자열을 거꾸로 뒤집기
            System.out.println(sb.toString());
        */

        /* 다른 방법 2 : sb.insert(0, digit) - 앞쪽에 계속 삽입하는 방법
            StringBuilder sb = new StringBuilder();
            while (!stack.isEmpty()) {
                sb.insert(0, stack.pop());
            }
            System.out.println(sb.toString());
        */
    }
}
