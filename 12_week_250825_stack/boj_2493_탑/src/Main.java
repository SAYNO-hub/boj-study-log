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
        int[] receivingTower = new int[N];
        Arrays.fill(receivingTower, 0); // 기본값 0

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            towers[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> stack = new ArrayDeque<>(); // 인덱스 저장

        for (int i = 0; i < N; i++) {
            // 스택에서 자기보다 작은 탑은 무조건 제거해야 함 → while 조건으로 바로 처리 가능
            while (!stack.isEmpty() && towers[stack.peek()] < towers[i]) {
                stack.pop();
            }
            // 루프 종료 후, 스택이 남아있으면 첫 번째 큰 탑이 스택 top → 답 저장
            if (!stack.isEmpty()) {
                receivingTower[i] = stack.peek() + 1;
            }

            /*
            기존 코드
            while (!stack.isEmpty()) {
                if (towers[stack.peek()] < towers[i]) {
                    stack.pop();
                } else {
                    receivingTower[i] = stack.peek() + 1;
                    break;
                }
            }
            */ 

            stack.push(i);
        }

        for (int value : receivingTower) {
            sb.append(value).append(' ');
        }
        System.out.println(sb.toString().trim());
    }
}
