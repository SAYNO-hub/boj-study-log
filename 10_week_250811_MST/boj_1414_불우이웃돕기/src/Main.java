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
        }
    }

    static int[] parent;

    static int find(int x) {
        return parent[x] == x ? x : (parent[x] = find(parent[x]));
    }

    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB)
            return false;
        parent[rootB] = rootA;
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        parent = new int[N];
        for (int i = 0; i < N; i++)
            parent[i] = i;

        long total = 0;
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < N; j++) {
                char c = line.charAt(j);
                int weight = 0;
                if ('a' <= c && c <= 'z')
                    weight = c - 'a' + 1;
                else if ('A' <= c && c <= 'Z')
                    weight = c - 'A' + 27;

                total += weight;

                // 0이 아닌 경우(케이블이 존재하는 경우) 모두 간선으로 추가
                // i와 j가 같을 때(c[i][i])는 항상 '0'이므로 weight가 0이라서 알아서 걸러짐
                if (weight > 0) edges.add(new Edge(i, j, weight));
            }
        }

        Collections.sort(edges);

        long mstWeight = 0;
        int edgesUsed = 0;
        int components = N; // 처음에는 N개의 컴포넌트가 존재

        for (Edge edge : edges) {
            if (union(edge.from, edge.to)) {
                mstWeight += edge.weight;
                edgesUsed++;
                components--;
            }
        }

        // 모든 컴퓨터가 연결되었는지 확인하는 더 정확한 방법
        // N=1인 경우 edgesUsed는 0이지만 components는 1이 되므로 이 조건이 더 안전합니다.
        if (components == 1) {
            System.out.println(total - mstWeight);
        } else {
            System.out.println(-1);
        }
    }
}
