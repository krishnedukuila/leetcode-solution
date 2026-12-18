class Solution {
    public List<Integer> spiralOrder(int[][] matrix){
        List<Integer> ans = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        int top = 0;
        int bottom = m-1;
        int left = 0;
        int right=  n-1;

        int count = 0;
        int total = m * n;

        while(count < total){

            for(int i =left; i<= right; i++){
                ans.add(matrix[top][i]);
                count++;
                if(count == total)break;
            }
            top++;
            if(count == total)break;

            for(int i = top; i<= bottom; i++){
                ans.add(matrix[i][right]);
                count++;
                if(count == total)break;
            }
            right--;
            if(count == total)break;

            for(int i = right; i>= left; i--){
                ans.add(matrix[bottom][i]);
                count++;
                if(count == total)break;
            }
            bottom--;
            if(count == total)break;

            for(int i = bottom; i>= top; i--){
                ans.add(matrix[i][left]);
                count++;
                if(count == total)break;
            }
            left++;
        }
        return ans; 
    }
}