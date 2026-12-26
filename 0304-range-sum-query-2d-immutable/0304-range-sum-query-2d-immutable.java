class NumMatrix 
{
    int pref[][];    

    public NumMatrix(int[][] matrix)
     {
        int row=matrix.length;
        int col=matrix[0].length;
        pref=new int[row+1][col+1];
        for(int i=1;i<row+1;i++)
        {
            for(int j=1;j<col+1;j++)
            {
                pref[i][j]=matrix[i-1][j-1]+pref[i-1][j]+pref[i][j-1]-pref[i-1][j-1];
            }
        }
        
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) 
    {
        return pref[row2+1][col2+1]-pref[row1][col2+1]-pref[row2+1][col1]+pref[row1][col1];
        
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */