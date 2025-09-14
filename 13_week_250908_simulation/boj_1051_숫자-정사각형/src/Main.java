import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        String line;

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] square = new int[N][M];
        for (int i = 0; i < N; i++) {
            line = br.readLine();
            for (int j = 0; j < M; j++) {
                square[i][j] = line.charAt(j) - '0';
            }
        }

        int maxSide = 1;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                int maxK = Math.min(N - i, M - j);

                for (int k = 1; k < maxK; k++) {
                    if (square[i][j] == square[i][j + k] &&
                            square[i][j] == square[i + k][j] &&
                            square[i][j] == square[i + k][j + k]) {

                        maxSide = Math.max(maxSide, k + 1);
                    }
                }
            }
        }
        System.out.println(maxSide * maxSide);
    }
}
