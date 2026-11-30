import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] arr= new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 구간합이니까 그냥 슬라이딩 윈도우 쓰면 될 듯
        int start = 0;
        int end = 0;
        int sum = 0;
        int cnt = 0;

        while(true) {
            if (sum == M) {
                cnt++;
            }
            if (sum <= M) {
                if (end == N) {
                    break;
                }
                sum += arr[end];
                end++;
            } else if (sum > M) {
                sum -= arr[start];
                start++;
            }
            
        }
        System.out.println(cnt);
    }
}