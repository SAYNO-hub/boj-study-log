import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String S = br.readLine();  // 문자열 S
        int q = Integer.parseInt(br.readLine());  // 질의의 수

        int n = S.length();  // 문자열의 길이

        // 각 문자의 누적합을 저장할 2차원 배열
        int[][] prefixSum = new int[26][n + 1];

        // 누적합 계산
        for (int i = 0; i < n; i++) {
            int charIndex = S.charAt(i) - 'a';  // 문자를 인덱스로 변환 : 현재 문자를 0~25 인덱스로 변환
            for (int j = 0; j < 26; j++) {
                prefixSum[j][i + 1] = prefixSum[j][i] + (j == charIndex ? 1 : 0);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());

            char alpha = st.nextToken().charAt(0); // 찾고자 하는 문자
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            int charIndex = alpha - 'a';  // 문자를 인덱스로 변환
            // 해당 문자의 누적합 배열에서 범위 내 등장 횟수 계산
            int count = prefixSum[charIndex][r + 1] - prefixSum[charIndex][l];
            // 문제 정의 기준이 문자열 S의 인덱스 0부터 시작이라서 누적합 배열을 1-based로 만들면, 실제 구간 합 계산에서 r+1을 해야 정확하게 포함됨

            sb.append(count).append("\n");  // 결과 저장
        }

        System.out.print(sb);
    }
}
