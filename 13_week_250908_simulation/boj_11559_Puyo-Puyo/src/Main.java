import java.io.*;
import java.util.*;

public class Main {
    // 12행 6열 고정
    static final int ROW = 12;
    static final int COL = 6;

    // 상하좌우 탐색 방향
    static final int[] dx = { -1, 1, 0, 0 };
    static final int[] dy = { 0, 0, -1, 1 };

    static char[][] field = new char[ROW][COL];
    static boolean[][] visited = new boolean[ROW][COL];

    // 뿌요 좌표와 색상을 저장하는 클래스
    static class Point {
        int r, c;
        char color;

        Point(int r, int c, char color) {
            this.r = r;
            this.c = c;
            this.color = color;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 입력: 12줄 × 6열
        for (int i = 0; i < ROW; i++) {
            String line = br.readLine();
            for (int j = 0; j < COL; j++) {
                field[i][j] = line.charAt(j);
            }
        }

        int result = simulate();
        System.out.println(result);
    }

    // 게임 시뮬레이션: 터뜨림 -> 중력 -> 반복
    static int simulate() {
        int chains = 0; // 연쇄 횟수 초기화

        // 터뜨릴 수 있는 뿌요가 없을 때까지 반복
        while (true) {
            if (!explode()) // 이번 턴에 터뜨릴 뿌요 없으면 종료
                break;
            drop(); // 뿌요 내려놓기
            chains++; // 연쇄 횟수 증가
        }

        return chains; // 최종 연쇄 횟수 반환
    }

    // BFS를 이용하여 4개 이상 연결된 뿌요 터뜨리기
    static boolean explode() {
        boolean anyExploded = false;

        // 방문 배열 초기화
        for (int i = 0; i < ROW; i++) {
            Arrays.fill(visited[i], false);
        }

        // 모든 칸 탐색
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COL; j++) {
                if (field[i][j] != '.' && !visited[i][j]) { // 빈칸이 아니고 방문하지 않았다면
                    List<Point> group = new ArrayList<>(); // 같은 색 뿌요 그룹
                    char color = field[i][j];
                    Queue<Point> q = new LinkedList<>();
                    q.add(new Point(i, j, color));
                    visited[i][j] = true;
                    group.add(new Point(i, j, color));

                    // BFS 탐색
                    while (!q.isEmpty()) {
                        Point p = q.poll();
                        for (int d = 0; d < 4; d++) {
                            int nr = p.r + dx[d];
                            int nc = p.c + dy[d];

                            // 범위 체크
                            if (nr < 0 || nr >= ROW || nc < 0 || nc >= COL)
                                continue;
                            if (visited[nr][nc])
                                continue; // 이미 방문한 곳이면 건너뜀
                            if (field[nr][nc] == color) {
                                visited[nr][nc] = true;
                                q.add(new Point(nr, nc, color));
                                group.add(new Point(nr, nc, color));
                            }
                        }
                    }

                    // 그룹 크기가 4 이상이면 터뜨림
                    if (group.size() >= 4) {
                        anyExploded = true;
                        for (Point p : group) {
                            field[p.r][p.c] = '.'; // 뿌요 제거
                        }
                    }
                }
            }
        }

        return anyExploded;
    }

    // 중력 적용: 뿌요를 아래로 떨어뜨리기
    static void drop() {
        for (int c = 0; c < COL; c++) { // 각 열마다
            int writeRow = ROW - 1; // 뿌요를 내려놓을 위치
            for (int r = ROW - 1; r >= 0; r--) { // 아래에서 위로 탐색
                if (field[r][c] != '.') {
                    char ch = field[r][c];
                    field[r][c] = '.'; // 원래 위치 비우기
                    field[writeRow][c] = ch; // 빈칸으로 이동
                    writeRow--; // 다음 내려갈 위치
                }
            }
        }
    }
}
