import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static final int SIZE = 5;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[][] bingo = new int[SIZE][SIZE];
        StringTokenizer st;

        // 1) 빙고판 입력
        for (int i = 0; i < SIZE; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < SIZE; j++) {
                bingo[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 2) 부른 숫자 입력
        int[] numbers = new int[SIZE * SIZE];
        for (int i = 0; i < SIZE; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < SIZE; j++) {
                numbers[i * SIZE + j] = Integer.parseInt(st.nextToken());
            }
        }

        // 3) 숫자 호출
        for (int callIdx = 0; callIdx < SIZE * SIZE; callIdx++) {
            markNumber(bingo, numbers[callIdx]);

            if (countBingoLines(bingo) >= 3) {
                System.out.println(callIdx + 1);
                break;
            }
        }
    }

    // 숫자 체크
    private static void markNumber(int[][] board, int num) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == num) {
                    board[i][j] = 0;
                    return; // 숫자는 0~25 중 한 개씩만 존재하므로 체크 후 반환
                }
            }
        }
    }

    // 빙고 줄 개수 계산
    private static int countBingoLines(int[][] board) {
        int count = 0;

        // 가로 + 세로
        for (int i = 0; i < SIZE; i++) {
            boolean rowComplete = true;
            boolean colComplete = true;

            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] != 0)
                    rowComplete = false;
                if (board[j][i] != 0)
                    colComplete = false;
            }
            if (rowComplete)
                count++;
            if (colComplete)
                count++;
        }

        // 대각선
        boolean diag1 = true, diag2 = true;
        for (int i = 0; i < SIZE; i++) {
            if (board[i][i] != 0)
                diag1 = false;
            if (board[i][SIZE - 1 - i] != 0)
                diag2 = false;
        }
        if (diag1)
            count++;
        if (diag2)
            count++;

        return count;
    }
}
