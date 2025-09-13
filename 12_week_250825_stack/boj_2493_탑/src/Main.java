import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        int[] towers = new int[N];
        int[] answer = new int[N];
        Arrays.fill(answer, 0); // 기본값 0

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            towers[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> stack = new ArrayDeque<>(); // 인덱스 저장

        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty()) {
                if (towers[stack.peek()] < towers[i]) {
                    stack.pop();
                } else {
                    answer[i] = stack.peek() + 1;
                    break;
                }
            }

            stack.push(i);
        }

        for (int value : answer) {
            sb.append(value).append(' ');
        }
        System.out.println(sb.toString().trim());
    }
}
