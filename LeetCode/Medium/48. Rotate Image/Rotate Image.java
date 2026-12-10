class Solution {
    public void rotate(int[][] matrix) {

        int[][] tmp = new int[matrix.length][matrix.length];
        for (int i=0; i<matrix.length; i++) {
            for (int j=0; j< matrix.length; j++) {
                tmp[j][matrix.length-1-i] = matrix[i][j];
            }
        }

        for (int i=0; i<matrix.length; i++) {
            for (int j=0; j<matrix.length; j++) {
                matrix[i][j] = tmp[i][j];
            }
        }
    }

}
