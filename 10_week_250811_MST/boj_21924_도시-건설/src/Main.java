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
        /* this.weight - o.weight 는 큰 값/작은 값에 따라 오버플로우 위험. Integer.compare 사용이 더 안전 */
    }

    static int[] parent;

    // Union-Find: find with path compression
    static int find(int x) {
        return parent[x] == x ? x : (parent[x] = find(parent[x]));
    }

    // Union-Find: union sets, return false if already connected
    static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB)
            return false; // already connected
        parent[rootB] = rootA; // merge sets
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        int[] parent = new int[V + 1];
        for (int i = 1; i <= V; i++)
            parent[i] = i;

        long total = 0;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());

            total += weight;
            edges.add(new Edge(from, to, weight));
        }
        Collections.sort(edges);

        long mstWeight = 0;
        int edgesUsed = 0;

        for (Edge edge : edges) {
            if (union(edge.from, edge.to)) {
                mstWeight += edge.weight;

                if (++edgesUsed == V - 1)
                    break; // MST complete
            }
        }

        System.out.println((edgesUsed != V - 1) ? "-1" : (total - mstWeight));
    }
}
