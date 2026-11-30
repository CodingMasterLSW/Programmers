import java.io.*;
import java.util.*;

class Main {

    static int start;
    static int end;
    static int minValue = Integer.MAX_VALUE;
    static boolean[] visited = new boolean[100001];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        start = Integer.parseInt(st.nextToken());
        end = Integer.parseInt(st.nextToken());

        bfs(start);
        System.out.println(minValue);
        // 코드 작성
    }

    public static void bfs(int start) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{start, 0});
        visited[start] = true;

        while(!q.isEmpty()) {
            int[] current = q.poll();
            
            // 판별 조건
            if (current[0] == end) {
                minValue = Math.min(current[1], minValue);
                return;
            }


            int v1 = current[0] + 1;
            
            if (v1 >= 0 && v1 <= 100000 && !visited[v1] && !visited[v1]) {
                q.offer(new int[]{v1, current[1] + 1});
                visited[v1] = true;
            }

            int v2 = current[0] - 1;
            if (v2 >= 0 && v2 <= 100000 && !visited[v2]) {
                q.offer(new int[]{v2, current[1] + 1});
                visited[v2] = true;
            }

            int v3 = current[0] * 2;

            if (v3 >= 0 && v3 <= 100000 && !visited[v3]) {
                q.offer(new int[]{v3, current[1] + 1});
                visited[v3] = true;
            }
        }
    }
}