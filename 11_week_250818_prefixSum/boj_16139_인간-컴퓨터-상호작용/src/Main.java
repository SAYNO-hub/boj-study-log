import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        // 빠른 입출력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // S: 입력 문자열, q: 질의 개수, n: 문자열 S의 길이
        String S = br.readLine();
        int q = Integer.parseInt(br.readLine());
        int n = S.length();

        // 각 알파벳 누적합 배열 (0~25, 1-based indexing)
        int[][] prefixSum = new int[26][n + 1];

        // 누적합 계산
        for (int i = 0; i < n; i++) {
            // 문자를 인덱스로 변환 : 현재 문자를 0~25 인덱스로 변환
            int charIndex = S.charAt(i) - 'a';
            for (int j = 0; j < 26; j++) {
                prefixSum[j][i + 1] = prefixSum[j][i] + (j == charIndex ? 1 : 0);
            }
        }

        // 질의 처리
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());

            // 찾고자 하는 문자
            char targetChar = st.nextToken().charAt(0);
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            int charIdx = targetChar - 'a';
            // 해당 문자의 누적합 배열에서 범위 내 등장 횟수 계산
            int count = prefixSum[charIdx][r + 1] - prefixSum[charIdx][l];
            // 문제 정의 기준이 0-based 문자열 > 누적합 배열을 1-based로 만들면, 실제 구간 합 계산에서 l ~ r+1을 해야 정확함

            // 결과 저장
            sb.append(count).append("\n");
        }

        // 결과 출력
        System.out.print(sb);
    }
}
