class Solution {
    public void rotate(int[][] matrix) {
        // 대각 뒤집기: 가로줄 -> 세로줄로 변경 (행, 열 변경)
        // 이후 중앙선 기준으로 좌우 뒤집기

        int n = matrix.length;
        for (int i=0; i<n; i++) {
            for (int j=i+1; j<n; j++) {
                // tmp을 만들고, 덮어씌우고, 두 개를 교체
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = tmp;
            }
        }

        for (int i=0; i<n; i++) {
            for (int j=0; j<n/2; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[i][n-1-j];
                matrix[i][n-1-j] = tmp;
            }
        }

        for (int i=0; i<n; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
    }
}

