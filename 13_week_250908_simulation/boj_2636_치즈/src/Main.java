import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    // 오른쪽, 아래, 왼쪽, 위 (시계 방향)
    static final int[] dx = { 0, 1, 0, -1 };
    static final int[] dy = { 1, 0, -1, 0 };

    // 좌표 저장용 내부 클래스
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

        int row = Integer.parseInt(st.nextToken());
        int col = Integer.parseInt(st.nextToken());

        int[][] board = new int[row][col];
        int cheeseCount = 0;

        for (int i = 0; i < row; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < col; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());

                if (board[i][j] == 1)
                    cheeseCount++;
            }
        }

        int time = 0;
        int lastCheese = cheeseCount;

        while (cheeseCount > 0) {
            lastCheese = cheeseCount;

            // 공기 탐색 및 치즈 녹이기
            boolean[][] visited = new boolean[row][col];
            Queue<Point> q = new LinkedList<>();
            q.add(new Point(0, 0)); // 또는 판 가장자리 공기 시작 지점
            visited[0][0] = true;

            while (!q.isEmpty()) {
                Point p = q.poll();
                for (int dir = 0; dir < 4; dir++) {
                    int nx = p.x + dx[dir];
                    int ny = p.y + dy[dir];

                    // 범위 체크
                    if (nx < 0 || nx >= row || ny < 0 || ny >= col)
                        continue;
                    if (visited[nx][ny])
                        continue;

                    visited[nx][ny] = true;

                    if (board[nx][ny] == 1) {
                        // 치즈 녹이기
                        board[nx][ny] = 0;
                        cheeseCount--;
                    } else {
                        // 빈 칸이면 계속 탐색
                        q.add(new Point(nx, ny));
                    }
                }
            }
            time++;
        }

        // 출력
        System.out.println(time);
        System.out.println(lastCheese);
    }
}
