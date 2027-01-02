class Solution {
    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        char board[][] = new char[n][n];
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < n ; j++){
                board[i][j] = '.';
            }
        }
        solve(0 , board , ans , n);
        return ans;
    }

    public boolean safe(int row , int col , char[][] board , int n){
        int duprow = row;
        int dupcol = col;

        while(row >= 0 && col >=0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row--;
            col--;
        }

        row = duprow;
        col = dupcol;

        while(col >= 0){
            if(board[row][col] == 'Q'){
                return false;
            }
            col--;
        }

        row = duprow;
        col = dupcol;

        while(row < n && col >= 0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row++;
            col--;
        }

        return true;
    }


    void solve(int col , char[][]board , List<List<String>> ans , int n){
        if(col == n){
            List<String> currentBoard = new ArrayList<>();

            for(int i = 0 ; i < n ; i++){
                currentBoard.add(new String(board[i]));
            }

            ans.add(currentBoard);
            return;
        }

        for(int r = 0 ; r < n ; r++){
            if(safe(r , col , board , n)){
                board[r][col] = 'Q';
                solve(col+1 , board , ans , n);
                board[r][col] = '.';
            }
        }
    }
}

    