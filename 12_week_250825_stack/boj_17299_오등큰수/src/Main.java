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
        int[] F = new int[1000001]; // 등장 횟수
        int[] ngf = new int[N]; // Next Greater Frequency
        Arrays.fill(ngf, -1); // 기본값 -1

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            F[A[i]]++; // 등장 횟수 계산
        }

        // NGF 후보 인덱스 저장
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < N; i++) {
            // 현재 수보다 등장 횟수가 적은 수는 스택에서 제거
            while (!stack.isEmpty() && F[A[stack.peek()]] < F[A[i]]) {
                ngf[stack.pop()] = A[i];
            }
            stack.push(i);
        }

        // 참고 : 스택에 남아 있는 인덱스들의 NGF는 -1
        // while (!stack.isEmpty()) {
        // result[stack.pop()] = -1;
        // }

        StringBuilder sb = new StringBuilder();
        for (int value : ngf) {
            sb.append(value).append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
