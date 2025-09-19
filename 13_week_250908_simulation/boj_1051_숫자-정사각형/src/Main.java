import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static int[][] square;
    private static int N, M;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        square = new int[N][M];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                square[i][j] = line.charAt(j) - '0';
            }
        }

        int maxSquare = findMaxSquare();
        System.out.println(maxSquare * maxSquare);
    }

    private static int findMaxSquare() {
        int maxSide = 1; // 최소 정사각형 1x1
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                int maxK = Math.min(N - i, M - j);

                for (int k = 1; k < maxK; k++) { // 변 길이 k
                    if (isValidSquare(i, j, k)) {
                        maxSide = Math.max(maxSide, k + 1);
                    }
                }
            }
        }

        return maxSide;
    }

    // (i,j)를 좌상단으로 하는 변 길이 k의 정사각형이 모두 같은지 검사
    private static boolean isValidSquare(int i, int j, int k) {
        int num = square[i][j];
        return square[i][j + k] == num &&
                square[i + k][j] == num &&
                square[i + k][j + k] == num;
    }
}
