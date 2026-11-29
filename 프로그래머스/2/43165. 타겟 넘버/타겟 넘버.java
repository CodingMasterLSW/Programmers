import java.util.*;

class Solution {
    
    static int cnt = 0;
    
    public int solution(int[] numbers, int target) {
        bfs(numbers, target);
        return cnt;
    }
    
    public void bfs(int[] numbers, int target) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, numbers[0]});
        q.offer(new int[]{0, -numbers[0]});
        
        while(!q.isEmpty()) {
            
            int[] current = q.poll();            
            
            int currentIdx = current[0]; 
            int currentSum = current[1];

            
            if (currentIdx == numbers.length-1) {
                if (current[1] == target) {
                    cnt++;
                }
                continue;
            }
            
   
            q.offer(new int[]{currentIdx + 1, currentSum + numbers[currentIdx+1]});
            q.offer(new int[]{currentIdx + 1, currentSum - numbers[currentIdx+1]});

            
        
        }
        
    }
}