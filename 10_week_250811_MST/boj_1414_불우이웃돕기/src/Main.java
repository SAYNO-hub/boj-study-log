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
                if ('a' <= c && c <= 'z') // 비용 1~26
                    weight = c - 'a' + 1;
                else if ('A' <= c && c <= 'Z') // 비용 27~52
                    weight = c - 'A' + 27;

                total += weight;

                // 0이 아닌 경우(케이블이 존재하는 경우) 모두 간선으로 추가
                // i와 j가 같을 때(c[i][i])는 항상 '0'이므로 weight가 0이라서 알아서 걸러짐
                if (weight > 0) edges.add(new Edge(i, j, weight));
                // 만약에 앞에서 처리를 하면 메모리를 덜 잡아먹음!!
                // 준혁님 코드는 앞에서 처리하고 나는 뒤에서 처리함 > 차이점 알기     
            }
        }

        Collections.sort(edges);

        long mstWeight = 0;
        int components = N; // 처음에는 N개의 컴포넌트가 존재

        // MST 계산: union 성공 시 mstWeight에 가중치 추가, components 감소
        for (Edge edge : edges) {
            if (union(edge.from, edge.to)) {
                mstWeight += edge.weight;
                components--;
            }
        }

        // 모든 컴퓨터가 연결되었는지 확인하는 더 정확한 방법
        // N=1인 경우 edgesUsed는 0이지만 components는 1이 됨 > 더 확실
        if (components == 1) {
            System.out.println(total - mstWeight);
        } else {
            System.out.println(-1); // 모든 컴퓨터 연결 불가
        }
    }
}
