import java.io.*;
import java.util.*;

class Main {

    static int N;
    static int M;
    static int[][] graph;
    static int[] row = {-1, 1, 0, 0};
    static int[] col = {0, 0, -1, 1};
    static int time = Integer.MIN_VALUE;


    public static void main(String[] args) throws IOException {
        // 행열 바뀌어서 주어짐;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        
        graph = new int[N][M];

        List<int[]> startPoint = new ArrayList<>();
        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j=0; j<M; j++) {
                graph[i][j] = Integer.parseInt(st.nextToken());
                if (graph[i][j] == 1) {
                    startPoint.add(new int[]{i, j, 0});
                }
            }
        }    
        bfs(startPoint);

        for (int i=0; i<N; i++) {
            for (int j=0; j<M; j++) {
                if (graph[i][j] == 0) {
                    System.out.println(-1);
                    return;
                }
            }
        }
        System.out.println(time);
    }

    public static void bfs(List<int[]> startPoints) {
        Queue<int[]> q = new ArrayDeque<>();
        for (int[] s : startPoints) {
            q.offer(s);
        }

        // 시간의 흐름을 기억해야 하는데 / sum 하나 넣지 뭐
        while(!q.isEmpty()) {
            int[] current = q.poll();

            time = Math.max(current[2], time);

            // 동서남북만 
            for (int i=0; i<4; i++) {
                int nrow = row[i] + current[0];
                int ncol = col[i] + current[1];

                if (nrow < 0 || nrow >= N || ncol < 0 || ncol >= M) {
                    continue;
                }

                if (graph[nrow][ncol] != 0) {
                    continue;
                }
                graph[nrow][ncol] = 1; 
                //print();
                q.offer(new int[]{nrow, ncol, current[2] + 1});
            }
        }
    }

    public static void print() {
        for (int i=0; i<N; i++) {
            for (int j=0; j<M; j++) {
                System.out.print(graph[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
}
