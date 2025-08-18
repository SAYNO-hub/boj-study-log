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
            return this.weight - o.weight; // 오름차순 정렬
        }
    }

    // parent 배열: 각 정점이 속한 집합의 대표(root)를 저장
    // -> MST에서 사이클 체크와 집합 합치기 용도로 사용
    static int[] parent;

    // Union-Find find
    // : x가 속한 집합의 root(대표)를 찾음
    static int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    // Union-Find union
    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        // 이미 연결되어 있음(같은 집합) -> 사이클 방지
        if (rootA == rootB)
            return false;
        parent[rootB] = rootA; // 합치기
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken()); // 정점 수
        int E = Integer.parseInt(st.nextToken()); // 간선 수

        // parent 배열 초기화 -> 각 정점이 자기 자신을 루트로 시작
        parent = new int[V + 1];
        for (int i = 1; i <= V; i++)
            parent[i] = i;

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());

            edges.add(new Edge(from, to, weight));
        }

        // 간선 가중치 오름차순으로 정렬 -> 최소 구해야 하니까 가장 작은 간선부터 선택
        Collections.sort(edges);

        int mstWeight = 0;
        int count = 0;

        for (Edge edge : edges) {
            // 사이클이 없으면 (사이클 있으면 false 리턴)
            if (union(edge.from, edge.to)) { 
                mstWeight += edge.weight;
                count++;
                // MST는 V-1 개의 간선만 필요
                if (count == V - 1)
                    break; // MST 완성 시 종료 
            }
        }

        System.out.println(mstWeight);
    }
}
