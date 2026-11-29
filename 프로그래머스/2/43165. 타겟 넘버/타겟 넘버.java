import java.util.*;

class Solution {
    
    static char[] cal = {'+', '-'};
    static char[] tmp;
    static int max;
    static int cnt = 0;
    
    public int solution(int[] numbers, int target) {
        max = numbers.length;
        tmp = new char[max];
        dfs(0, target, numbers);
        return cnt;
    }
    
    public void dfs(int length, int target, int[] numbers) {
        // 종료 조건
        if (max == length) {
            int value = cal(numbers);
            if (value == target) {
                cnt++;
            }
            return;
        }
        
        for (char c : cal) {
            tmp[length] = c;
            dfs(length+1, target, numbers);
        }
        
    }
    
    public int cal(int[] numbers) {
        int sum = 0;
        
        for (int i=0; i<max; i++) {
            if (tmp[i] == '-') {
                sum -= numbers[i];
            } else if (tmp[i] == '+') {
                sum += numbers[i];
            }
        }
        return sum;
    }
}




// 완탐 백트래킹으로 풀면 안 되나 흠
// 기호는 +, - 두 개, depth = numbers.length - 1

