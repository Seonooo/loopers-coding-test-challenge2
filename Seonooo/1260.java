import java.io.*;
import java.util.*;

public class Main {
    static List<Integer>[] graph;
    static boolean[] visited;
    static StringBuilder sb = new StringBuilder();

    static int parseStringToInt(String token){
        return Integer.parseInt(token);
    }

    static void dfs(int v){
        Deque<Integer> dq = new ArrayDeque<>();
        dq.push(v);

        while(!dq.isEmpty()){
            int cur = dq.pop();
            if(visited[cur]) continue;
            visited[cur] = true;
            sb.append(cur).append(" ");

            List<Integer> adj = graph[cur];
            for(int i = adj.size() - 1; i >= 0; i--){
                int next = adj.get(i);
                if(!visited[next]) dq.push(next);
            }
        }
    }

    static void bfs(int v){
        Queue<Integer> queue = new ArrayDeque<>();
        visited[v] = true;
        queue.offer(v);

        while(!queue.isEmpty()){
            int cur = queue.poll();
            sb.append(cur).append(" ");

            for(int next : graph[cur]){
                if(!visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = parseStringToInt(st.nextToken());
        int m = parseStringToInt(st.nextToken());
        int v = parseStringToInt(st.nextToken());

        graph = new ArrayList[n+1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int a = parseStringToInt(st.nextToken());
            int b = parseStringToInt(st.nextToken());
            graph[a].add(b);
            graph[b].add(a);
        }

        for (int i = 1; i <= n; i++) {
            Collections.sort(graph[i]);
        }

        visited = new boolean[n+1];
        dfs(v);

        visited = new boolean[n+1];
        sb.append("\n");
        bfs(v);

        System.out.print(sb);
    }
}