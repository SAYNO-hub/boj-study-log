import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int[][] bingo = new int[5][5];
        for (int i = 0; i < 5; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 5; j++) {
                bingo[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] numbers = new int[25];
        for (int i = 0; i < 5; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 5; j++) {
                numbers[i * 5 + j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int callIdx = 0; callIdx < 25; callIdx++) {
            int num = numbers[callIdx];

            // 1) 숫자 위치 찾기
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    if (bingo[i][j] == num) {
                        bingo[i][j] = 0; // 체크 표시
                    }
                }
            }

            // 2) 빙고 줄 개수 계산
            int count = 0;

            // 가로
            for (int i = 0; i < 5; i++) {
                boolean complete = true;
                for (int j = 0; j < 5; j++) {
                    if (bingo[i][j] != 0)
                        complete = false;
                }
                if (complete)
                    count++;
            }

            // 세로
            for (int j = 0; j < 5; j++) {
                boolean complete = true;
                for (int i = 0; i < 5; i++) {
                    if (bingo[i][j] != 0)
                        complete = false;
                }
                if (complete)
                    count++;
            }

            // 대각선
            boolean diag1 = true, diag2 = true;
            for (int i = 0; i < 5; i++) {
                if (bingo[i][i] != 0)
                    diag1 = false;
                if (bingo[i][4 - i] != 0)
                    diag2 = false;
            }
            if (diag1)
                count++;
            if (diag2)
                count++;

            if (count >= 3) {
                System.out.println(callIdx + 1); // 몇 번째 숫자
                break;
            }
        }

    }
}
