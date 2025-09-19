import java.io.*;
import java.util.*;

public class Main {
    // 보드 크기 : 12행 x 6열 고정
    static final int ROWS = 12;
    static final int COLS = 6;

    // BFS 탐색 방향: 상, 하, 좌, 우
    static final int[] dx = { -1, 1, 0, 0 };
    static final int[] dy = { 0, 0, -1, 1 };

    static char[][] field = new char[ROWS][COLS];
    static boolean[][] visited = new boolean[ROWS][COLS];

    // 행, 열, 색 정보를 담는 뿌요 좌표 클래스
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
        for (int i = 0; i < ROWS; i++) {
            String line = br.readLine();
            for (int j = 0; j < COLS; j++) {
                field[i][j] = line.charAt(j);
            }
        }

        // 시뮬레이션 실행 후 총 연쇄 횟수 출력
        System.out.println(runSimulation());
    }

    // 전체 게임 시뮬레이션: 터뜨리기 -> 중력 적용 -> 반복
    static int runSimulation() {
        int chains = 0; // 연쇄 횟수 초기화

        // 터뜨릴 수 있는 뿌요가 없을 때까지 반복
        while (true) {
            if (!explode()) // 이번 턴에 터뜨릴 뿌요 없으면 종료
                break;
            applyGravity(); // 뿌요 내려놓기
            chains++; // 연쇄 횟수 증가
        }

        return chains; // 최종 연쇄 횟수 반환
    }

    // BFS로 4개 이상 연결된 뿌요 그룹을 찾아 제거
    static boolean explode() {
        boolean popped = false;
        // 방문 배열 초기화
        resetVisited();

        // 모든 칸 탐색
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (field[r][c] != '.' && !visited[r][c]) { // 빈칸이 아니고 방문하지 않았다면
                    List<Point> group = bfsGroup(r, c, field[r][c]);

                    // 그룹 크기가 4 이상이면 터뜨림
                    if (group.size() >= 4) {
                        popped = true;
                        for (Point p : group) {
                            field[p.r][p.c] = '.'; // 뿌요 제거
                        }
                    }
                }
            }
        }

        return popped;
    }

    // 같은 색의 연결된 뿌요들을 BFS로 탐색
    private static List<Point> bfsGroup(int startR, int startC, char color) {
        List<Point> group = new ArrayList<>(); // 같은 색 뿌요 그룹
        Queue<Point> q = new LinkedList<>();
        q.add(new Point(startR, startC, color));
        visited[startR][startC] = true;
        group.add(new Point(startR, startC, color));

        // BFS 탐색
        while (!q.isEmpty()) {
            Point cur = q.poll();
            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dx[d];
                int nc = cur.c + dy[d];

                // 범위 체크와 방문 여부 체크 : 이미 방문한 곳이면 건너뜀
                if (!inBounds(nr, nc) || visited[nr][nc])
                    continue;

                if (field[nr][nc] == color) {
                    visited[nr][nc] = true;
                    q.add(new Point(nr, nc, color));
                    group.add(new Point(nr, nc, color));
                }
            }
        }

        return group;
    }

    // 중력 적용: 뿌요를 아래로 떨어뜨리기
    static void applyGravity() {
        for (int c = 0; c < COLS; c++) { // 각 열마다
            int writeRow = ROWS - 1; // 뿌요를 내려놓을 위치
            for (int r = ROWS - 1; r >= 0; r--) { // 아래에서 위로 탐색
                if (field[r][c] != '.') {
                    char temp = field[r][c];
                    field[r][c] = '.'; // 원래 위치 비우기
                    field[writeRow--][c] = temp; // 빈칸으로 이동, 다음 내려갈 위치 적용
                }
            }
        }
    }

    // 다음 BFS 탐색을 위한 visited 배열 초기화
    static void resetVisited() {
        for (int i = 0; i < ROWS; i++) {
            Arrays.fill(visited[i], false);
        }
    }

    // 좌표가 보드 범위 내에 있는지 확인
    private static boolean inBounds(int r, int c) {
        return r >= 0 && r < ROWS && c >= 0 && c < COLS;
    }
}
