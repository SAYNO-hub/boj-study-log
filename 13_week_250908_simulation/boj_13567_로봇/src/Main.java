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
                x += dx[dir] * num;
                y += dy[dir] * num;

                // 중간 범위 체크
                // MOVE 후 좌표가 범위를 벗어나면 즉시 -1 출력 후 프로그램 종료
                // 범위 체크를 main 메소드 내에서 바로 처리하기 위해 return 사용
                if (x < 0 || x > M || y < 0 || y > M) {
                    System.out.println(-1);
                    return; // 즉시 종료
                }

            } else { // command == "TURN"
                if (num == 0) { // TURN 0
                    dir = (dir + 1) % 4;
                } else { // TURN 1
                    dir = (dir + 3) % 4;
                }
            }
        }

        System.out.println((0 <= x && x <= M && 0 <= y && y <= M) ? x + " " + y : -1);
    }
}
