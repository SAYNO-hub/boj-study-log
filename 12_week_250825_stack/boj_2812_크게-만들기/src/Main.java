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

        String original = br.readLine();
        int[] num = new int[N];
        for (int i = 0; i < N; i++) {
            num[i] = original.charAt(i) - '0';
        }

        Stack<Integer> stack = new Stack<>();
        int poppedCount = 0;
        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty() && (poppedCount < K) && (stack.peek() < num[i])) {
                stack.pop();
                poppedCount++;
            }
            stack.push(num[i]);
        }

        if (poppedCount != K) {
            for (int i = 0; i < K - poppedCount; i++) {
                stack.pop();
            }
        }

        // 스택에는 bottom -> top 순서로 최종 자리들이 남아있다.
        // 스택 내부의 저장 순서(= 배열처럼 index 0부터)를 그대로 읽음.
        StringBuilder sb = new StringBuilder();
        for (int digit : stack) { 
            sb.append(digit);
        }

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

        System.out.println(sb);
    }
}
