import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    private static int[][] room;
    private static int N, M;

    // d : 0 북, 1 동, 2 남, 3 서
    private static int[] dx = { -1, 0, +1, 0 };
    private static int[] dy = { 0, +1, 0, -1 };

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        room = new int[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                room[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int cleaned = cleanRoom(x, y, d);
        System.out.println(cleaned);
    }

    private static int cleanRoom(int x, int y, int d) {
        int count = 0;

        while (true) {
            // 1. 현재 칸 청소
            count += cleanCurrentCell(x, y);

            // true → 이미 이동했으니 계속 진행
            // false → 이동 못했으니 후진하거나 종료
            boolean moved = false;

            // 2. 왼쪽 방향 회전하며 4방향 확인
            for (int i = 0; i < 4; i++) {
                d = (d + 3) % 4; // 왼쪽 회전
                int nx = x + dx[d];
                int ny = y + dy[d];

                if (isInBounds(nx, ny) && room[nx][ny] == 0) {
                    x = nx;
                    y = ny;
                    moved = true; // 이동했음
                    break; // 한 칸 이동하면 다시 while 반복
                }
            }

            if (!moved) {
                // 3. 4방향 모두 청소된 경우 후진
                int back = (d + 2) % 4;
                int bx = x + dx[back];
                int by = y + dy[back];

                if (!isInBounds(bx, by) || room[bx][by] == 1) {
                    // 뒤가 벽이면 종료
                    break;
                } else {
                    x = bx;
                    y = by; // 방향 유지하고 후진
                }
            }
        }

        return count;
    }

    private static int cleanCurrentCell(int x, int y) {
        if (room[x][y] == 0) {
            room[x][y] = 2;
            return 1;
        }
        return 0;
    }


    private static boolean isInBounds(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}
