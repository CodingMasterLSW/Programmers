import java.io.*;
import java.util.*;

class Main {
    static int N;
    static int M;
    static char[][] graph;
    static int[] row = {-1, 1, 0, 0};
    static int[] col = {0, 0, -1, 1};
    static boolean[][] visited;

    static int result = 0;
    public static void main(String[] args) throws IOException {
        // 코드 작성

        // 탈출 조건: 행 / 열이 끝점에 도달했을 때

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        graph = new char[N][M];
        visited = new boolean[N][M];

        List<int[]> fires = new ArrayList<>();
        int[] start = null;

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            String s = st.nextToken();
            for (int j=0; j<M; j++) {
                graph[i][j] = s.charAt(j);
                if (graph[i][j] == 'F') {
                    fires.add(new int[]{i, j, 1, 0});
                }
                if (graph[i][j] == 'J') {
                    start = new int[]{i, j, 1, 1};
                }
            }
        }

        bfs(fires, start);
        if (result == 0) {
            System.out.println("IMPOSSIBLE");
            return;
        }  
        System.out.println(result);
    }

    public static void bfs(List<int[]> fires, int[] start) {
        // 불이면 current[3] = 0, J면 current[3] = 1; 
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(start);
        visited[start[0]][start[1]] = true;

        for (int[] f : fires) {
            q.offer(f);
        }


        while(!q.isEmpty()) {
            int[] current = q.poll();
            if (current[3] == 1) {
                if (graph[current[0]][current[1]] == 'F') {
                    continue;
                }
                if (current[0] == 0 || current[0] == N-1 || current[1] == 0 || current[1] == M-1) {
                    result = current[2];
                    return;
                }  
            }

            for (int i=0; i<4; i++) {
                int nrow = row[i] + current[0];
                int ncol = col[i] + current[1];

                if (nrow < 0 || nrow >= N || ncol < 0 || ncol >= M) {
                    continue;
                }

                if (graph[nrow][ncol] == '#') {
                    continue;
                }

                if (current[3] == 0 && graph[nrow][ncol] == 'F') {
                    continue;
                }

                if (current[3] == 0) {
                    graph[nrow][ncol] = 'F';
                }

                if (current[3] == 1 && graph[nrow][ncol] != '.') {
                    continue;
                }

                if (current[3] == 1 && visited[nrow][ncol]) {
                    continue;
                }

                if (current[3] == 1) {
                    visited[nrow][ncol] = true;
                    graph[nrow][ncol] = 'J';
                    graph[current[0]][current[1]] = '.';
                }
                
                //print();
                q.offer(new int[]{nrow, ncol, current[2] + 1, current[3]});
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