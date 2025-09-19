import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    // 오른쪽, 아래, 왼쪽, 위 (시계 방향)
    static final int[] dx = { 0, 1, 0, -1 };
    static final int[] dy = { 1, 0, -1, 0 };

    // 2차원 좌표를 저장하는 클래스
    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int rows = Integer.parseInt(st.nextToken());
        int cols = Integer.parseInt(st.nextToken());

        int[][] board = new int[rows][cols];
        int cheeseCount = readBoard(br, rows, cols, board); // 입력과 초기 치즈 개수 읽기

        int hours = 0; // 총 시간
        int lastCheese = cheeseCount; // 마지막으로 남은 치즈 수

        // 모든 치즈가 녹을 때까지 반복
        while (cheeseCount > 0) {
            lastCheese = cheeseCount;
            cheeseCount = meltCheese(board, rows, cols, cheeseCount);

            // 1시간이 지나고 모든 탐색이 끝나 치즈를 녹인 후 시간 증가
            hours++;
        }

        // 총 시간과 마지막에 남았던 치즈 개수 출력
        System.out.println(hours);
        System.out.println(lastCheese);
    }

    // 보드 입력을 읽고 초기 치즈 개수를 반환
    private static int readBoard(BufferedReader br, int rows, int cols, int[][] board) throws Exception {
        int count = 0;

        for (int i = 0; i < rows; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < cols; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());

                if (board[i][j] == 1)
                    count++;
            }
        }

        return count;
    }

    // BFS를 통해 외부 공기를 탐색하고 인접한 치즈를 녹인다.
    // 1시간 후 남은 치즈 개수를 반환
    private static int meltCheese(int[][] board, int rows, int cols, int cheeseCount) {
        boolean[][] visited = new boolean[rows][cols];
        Queue<Point> q = new LinkedList<>();

        // (0,0)에서 시작: 판의 가장자리 외부 공기로 간주
        q.add(new Point(0, 0));
        visited[0][0] = true;

        while (!q.isEmpty()) {
            Point p = q.poll();
            for (int dir = 0; dir < 4; dir++) {
                int nx = p.x + dx[dir];
                int ny = p.y + dy[dir];

                // 배열 범위와 방문 여부 체크
                if (nx < 0 || nx >= rows || ny < 0 || ny >= cols)
                    continue;
                if (visited[nx][ny])
                    continue;

                visited[nx][ny] = true;

                if (board[nx][ny] == 1) {
                    // 치즈 녹이기
                    board[nx][ny] = 0;
                    cheeseCount--;
                } else {
                    // 빈 칸(공기)면 계속 탐색
                    q.add(new Point(nx, ny));
                }
            }
        }

        return cheeseCount;
    }
}
