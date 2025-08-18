import java.io.*;
import java.util.*;

public class Main {
    static class Edge implements Comparable<Edge> {
        int from, to, weight;

        Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge o) {
            return Integer.compare(this.weight, o.weight);
            // overflow 안전, 오름차순 정렬
        }
    }

    static int[] parent;

    // Union-Find find : 경로 압축
    static int find(int x) {
        return parent[x] == x ? x : (parent[x] = find(parent[x]));
    }

    // Union-Find union : 집합 합치기
    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        // 이미 같은 집합이면 false -> 사이클 방지
        if (rootA == rootB)
            return false;
        parent[rootB] = rootA; // 합치기
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine()); // 행성 개수

        List<Edge> edges = new ArrayList<>();

        // 행렬 입력 받기 (대각선 제외, i < j만 간선 추가)
        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= N; j++) {
                int weight = Integer.parseInt(st.nextToken());
                if (i < j) { // 중복 방지
                    edges.add(new Edge(i, j, weight));
                }
            }
        }

        // 오름차순
        Collections.sort(edges);

        // parent 배열 초기화 : 각 정점이 자기 자신을 루트로 시작
        int[] parent = new int[N + 1];
        for (int i = 1; i <= N; i++)
            parent[i] = i;

        long mstWeight = 0; // 합이 커질 수 있으니 long
        int edgesUsed = 0;

        for (Edge edge : edges) {
            if (union(edge.from, edge.to)) {
                mstWeight += edge.weight;

                if (++edgesUsed == N - 1)
                    break; // MST 완성 시 종료
            }
        }

        System.out.println(mstWeight);

    }
}
