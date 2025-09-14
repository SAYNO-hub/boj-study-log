import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    // 오 위 왼 아 : TURN 0 기준
    static final int[] dx = { +1, 0, -1, 0 };
    static final int[] dy = { 0, +1, 0, -1 };

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int M = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        int x = 0;
        int y = 0;
        int dir = 0;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            int num = Integer.parseInt(st.nextToken());

            if (command.equals("MOVE")) {
                int[] result = move(x, y, dir, num, M);
                if (result == null)
                    return; // 범위 벗어나면 즉시 종료
                x = result[0];
                y = result[1];
            } else { // TURN
                dir = turn(dir, num);
            }
        }

        System.out.println(x + " " + y);
    }

    // MOVE 명령 처리 및 범위 체크
    private static int[] move(int x, int y, int dir, int num, int M) {
        x += dx[dir] * num;
        y += dy[dir] * num;

        if (x < 0 || x > M || y < 0 || y > M) {
            System.out.println(-1);
            return null; // 범위 벗어나면 null 반환
        }
        return new int[] { x, y };
    }

    // TURN 명령 처리
    private static int turn(int dir, int num) {
        return (num == 0) ? (dir + 1) % 4 : (dir + 3) % 4;
    }
}
