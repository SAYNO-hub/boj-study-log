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

        StringBuilder sb = new StringBuilder();
        for (int digit : stack) { // 스택의 bottom부터 top까지 순서대로
            sb.append(digit);
        }

        System.out.println(sb);
    }
}
