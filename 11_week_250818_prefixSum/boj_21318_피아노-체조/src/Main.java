import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // N : 악보 난이도 배열 길이
        int N = Integer.parseInt(br.readLine());

        // 난이도 배열 (1-based indexing)
        int[] difficulty = new int[N + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            difficulty[i] = Integer.parseInt(st.nextToken());
        }

        // mistakes[i]: 1번부터 i번까지의 실수 횟수 누적합
        int[] mistakes = new int[N + 1];

        // 누적합 계산
        // 이전 문제 난이도보다 지금 문제 난이도가 낮으면 실수 발생 -> 누적하기
        for (int i = 2; i <= N; i++) {
            mistakes[i] = mistakes[i - 1]; // 이전까지 실수 합계
            if (difficulty[i - 1] > difficulty[i]) { // 이전 문제 난이도가 더 높으면 실수 발생
                mistakes[i]++; // 누적합 1 증가
            }
        }

        // Q: 질의 개수
        int Q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        // 각 질의 처리
        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            // 구간 [x, y]에서 실수 횟수 = mistakes[y] - mistakes[x]
            // mistakes[x]는 x 직전까지 누적합이므로 x 포함 구간 계산 시 이렇게 뺌
            // y 까지의 실수 - x 까지의 실수 = x+1 ~ y 까지 실수
            int count = mistakes[y] - mistakes[x];
            sb.append(count).append("\n");
        }

        // 결과 출력
        System.out.print(sb);
    }
}
