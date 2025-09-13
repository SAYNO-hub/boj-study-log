import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] A = new int[N];
        int[] F = new int[1000001]; // 수의 등장 횟수
        int[] result = new int[N];
        Arrays.fill(result, -1); // 기본값 -1

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            F[A[i]]++; // 등장 횟수 계산
        }

        // 스택은 "아직 NGF를 못 찾은 후보들”을 저장하는 도구
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < N; i++) {
            // 현재 수보다 등장 횟수가 적은 수는 스택에서 제거
            while (!stack.isEmpty() && F[A[stack.peek()]] < F[A[i]]) {
                result[stack.pop()] = A[i];
            }
            stack.push(i);
        }

        // 참고 : 스택에 남아 있는 인덱스들의 NGF는 -1
        // while (!stack.isEmpty()) {
        //     result[stack.pop()] = -1;
        // }

        // 결과 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(result[i]).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
