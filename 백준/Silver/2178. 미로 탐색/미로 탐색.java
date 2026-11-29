import java.io.*;
import java.util.*;

class Main {

    static int N;
    static int M;
    static int[][] graph;
    static int[] row = {-1, 1, 0, 0};
    static int[] col = {0, 0, -1, 1};
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        graph = new int[N][M];
        visited = new boolean[N][M];

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            String s = st.nextToken();
            for (int j=0; j<M; j++) {
                graph[i][j] = s.charAt(j) - '0';
            }
        }
        visited[0][0] = true;
        System.out.println(bfs(new int[]{0, 0, 1}));
    }

    public static int bfs(int[] startPoint) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(startPoint);

        while(!q.isEmpty()) {
            int[] current = q.poll();

            int currentR = current[0];
            int currentC = current[1];
            int cnt = current[2];

            for (int i=0; i<4; i++) {
                int nrow = row[i] + currentR;
                int ncol = col[i] + currentC;

                if (nrow < 0 || nrow >= N) {
                    continue;
                }
                if (ncol < 0 || ncol >= M) {
                    continue;
                }
                if (graph[nrow][ncol] == 0) {
                    continue;
                }
                if (visited[nrow][ncol]) {
                    continue;
                }
                visited[nrow][ncol] = true;

                // 종료 조건
                if (nrow == N-1 && ncol == M-1) {
                    return cnt + 1;
                }
                q.offer(new int[]{nrow, ncol, cnt+1});

            }
        }
        return -1;
    }
}