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
            return this.weight - o.weight; // 작을수록 앞 → 오름차순
        }
    }

    // Union-Find find
    static int find(int[] parent, int x) {
        return parent[x] == x ? x : (parent[x] = find(parent, parent[x]));
    }

    // Union-Find union
    static boolean union(int[] parent, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        // 이미 같은 집합 false 리턴 -> 사이클 방지
        if (rootA == rootB)
            return false;
        parent[rootB] = rootA; // 합치기
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input;

        while (!(input = br.readLine()).equals("0 0")) {
            StringTokenizer st = new StringTokenizer(input);

            int V = Integer.parseInt(st.nextToken()); // 정점 수
            int E = Integer.parseInt(st.nextToken()); // 간선 수

            // parent 배열 초기화 : 각 정점이 자기 자신을 루트로 시작
            int[] parent = new int[V];
            for (int i = 0; i < V; i++)
                parent[i] = i;

            int total = 0;
            List<Edge> edges = new ArrayList<>();
            for (int i = 0; i < E; i++) {
                st = new StringTokenizer(br.readLine());
                int from = Integer.parseInt(st.nextToken());
                int to = Integer.parseInt(st.nextToken());
                int weight = Integer.parseInt(st.nextToken());

                total += weight;
                edges.add(new Edge(from, to, weight));
            }

            // 오름차순 정렬
            Collections.sort(edges);

            int mstWeight = 0;
            int edgesUsed = 0;

            for (Edge edge : edges) {
                if (union(parent, edge.from, edge.to)) {
                    mstWeight += edge.weight;

                    if (++edgesUsed == V - 1)
                        break; // MST 완성 시 종료
                }
            }

            System.out.println(total - mstWeight);
        }

    }
}
