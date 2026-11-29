// bfs, dfs 될 것 같은데, dfs가 더 깔끔해보이긴 하지만, 
// 아까 bfs 공부했으니 bfs로 풉니다.

import java.util.*;

class Solution {
    
    static int[] row = {-1, 1, 0, 0};
    static int[] col = {0, 0, -1, 1};
    static int N;
    static int M;
    static int minValue = Integer.MAX_VALUE;
    static boolean[][] visited;
    
    public int solution(int[][] maps) {
        N = maps.length -1;
        M = maps[0].length - 1;
        visited = new boolean[N+1][M+1];
        bfs(maps);
        
        if (minValue == Integer.MAX_VALUE) {
            return -1;
        }
        return minValue;

    }
    
    public void bfs(int[][] maps) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0, 1});
        visited[0][0] = true;
        
        while(!q.isEmpty()) {
            int[] current = q.poll();
 
            if (current[0] == N && current[1] == M) {
                //System.out.println("이거 동작함?");
                minValue = Math.min(current[2], minValue);
                continue;
            }
            
            for (int i=0; i<4; i++) {
                int nrow = row[i] + current[0];
                int ncol = col[i] + current[1];
                
                if (nrow < 0 || nrow > N || ncol < 0 || ncol > M) {
                    continue;
                }
                
                if (visited[nrow][ncol] || maps[nrow][ncol] == 0) {
                    continue;
                }
                
                //System.out.println(Arrays.toString(current));
                visited[nrow][ncol] = true;
                q.offer(new int[]{nrow, ncol, current[2] + 1});
            }
        }
    }
}