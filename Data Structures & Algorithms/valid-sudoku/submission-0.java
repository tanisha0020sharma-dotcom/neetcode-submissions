class Solution 
{
    public boolean isValidSudoku(char[][] board) 
    {
        for(int row=0; row<board.length; row++)
        {
            for(int col=0; col<board.length; col++)
            {
                if(board[row][col]!='.')
                {
                    char num=board[row][col];
                    board[row][col]='.';
                    if(!isValid(board,row,col,num))
                    {
                        return false;
                    }
                    board[row][col]=num;
                }
                
            }
        }
        return true;
    }
    public boolean isValid(char[][] board,int row,int col,char num)
    {
        for(int i=0;i<9;i++)
        {
            if(board[row][i]==num || board[i][col]==num)
            {
                return false;
            }
        }
        int rowStart=row-row%3;
        int colStart=col-col%3;
        for(int i=rowStart;i<rowStart+3;i++)
        {
            for(int j=colStart;j<colStart+3;j++)
            {
                if(board[i][j]==num)
                {
                    return false;
                }
            }
        }
        return true;
    }
}
