import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    // 오른쪽, 아래, 왼쪽, 위 (시계 방향 : 오른쪽 회전)
    static final int[] dx = { 0, 1, 0, -1 };
    static final int[] dy = { 1, 0, -1, 0 };

    static class Turn {
        int time;
        char dir; // 'L' or 'D'

        Turn(int time, char dir) {
            this.time = time;
            this.dir = dir;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine()); // 보드 사이즈
        int K = Integer.parseInt(br.readLine()); // 사과 개수

        int[][] board = new int[N + 1][N+ 1];
        for (int i = 1; i <= K; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            board[r][c] = 1; // 사과
        }

        // 방향 전환 명령 관리 : 시간, 방향
        Queue<Turn> turns = new LinkedList<>();
        int L = Integer.parseInt(br.readLine()); // 뱀 방향 변환 횟수
        for (int i = 0; i < L; i++) {
            st = new StringTokenizer(br.readLine());
            int X = Integer.parseInt(st.nextToken()); // 시간
            char C = st.nextToken().charAt(0); // 방향, 한 글자만 저장
            
            turns.add(new Turn(X, C));
        }

        int elapsedTime = simulateGame(board, N, turns);
        System.out.println(elapsedTime);
    }

    private static int simulateGame(int[][] board, int boardSize, Queue<Turn> turns) {
        
        // 뱀 몸 관리 : 머리, 꼬리
        Deque<int[]> snake = new ArrayDeque<>();
        snake.add(new int[]{1, 1});
        board[1][1] = 2; // 뱀 몸 표시

        int time = 0;
        int dir = 0; // 처음엔 오른쪽

        while (true) {
            time++;
            int[] head = snake.peekFirst();
            int nx = head[0] + dx[dir];
            int ny = head[1] + dy[dir];

            // 벽 또는 자기 몸 충돌
            if (isCollision(nx, ny, boardSize, board)) break;

            // 이동
            if (board[nx][ny] == 1) { // 사과
                board[nx][ny] = 2;
                snake.addFirst(new int[]{nx, ny});
            } else { // 빈 칸
                board[nx][ny] = 2;
                snake.addFirst(new int[]{nx, ny});
                int[] tail = snake.removeLast();
                board[tail[0]][tail[1]] = 0;
            }

            // 방향 전환
            if (!turns.isEmpty() && turns.peek().time == time) {
                dir = turnDirection(dir, turns.poll().dir);
            }
        }

        return time;
    }

    private static boolean isCollision(int x, int y, int size, int[][] board) {
        return x < 1 || x > size || y < 1 || y > size || board[x][y] == 2;
    }

    private static int turnDirection(int currentDirection, char turn) {
        return (turn == 'L') ? (currentDirection + 3) % 4 : (currentDirection + 1) % 4;
    }
}
