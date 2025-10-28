package org.saijava;

public class solvesudoku {
    public static void main(String args[])
    {
        char[][] board= new char[9][9];
        for(int i=0;i<board.length;i++) {
            for (int j = 0; j < board.length; j++) {
                if (i == 0 && j == 0) {
                    board[i][j] = 5;
                }
                if (i == 0 && j == 1) {
                    board[i][j] = 3;
                }
                if (i == 0 && j == 4) {
                    board[i][j] = 7;
                }

                if (i == 1 && j == 0) {
                    board[i][j] = 6;
                }
                if (i == 1 && j == 3) {
                    board[i][j] = 1;
                }
                if (i == 1 && j == 4) {
                    board[i][j] = 9;
                }
                if (i == 1 && j == 5) {
                    board[i][j] = 5;
                }
                if (i == 2 && j == 1) {
                    board[i][j] = 9;
                }
                if (i == 2 && j == 2) {
                    board[i][j] = 8;
                }
                if (i == 2 && j == 7) {
                    board[i][j] = 6;
                }
                if (i == 3 && j == 0) {
                    board[i][j] = 8;
                }
                if (i == 3 && j == 4) {
                    board[i][j] = 6;
                }
                if (i == 3 && j == 8) {
                    board[i][j] = 3;
                }
                if (i == 4 && j == 0) {
                    board[i][j] = 4;
                }
                if (i == 4 && j == 3) {
                    board[i][j] = 8;
                }
                if (i == 4 && j == 5) {
                    board[i][j] = 3;
                }
                if (i == 4 && j == 8) {
                    board[i][j] = 1;
                }
                if (i == 5 && j == 0) {
                    board[i][j] = 7;
                }
                if (i == 5 && j == 4) {
                    board[i][j] = 2;
                }
                if (i == 5 && j == 8) {
                    board[i][j] = 6;
                }
                if (i == 6 && j == 1) {
                    board[i][j] = 6;
                }
                if (i == 6 && j == 6) {
                    board[i][j] = 2;
                }
                if (i == 6 && j == 7) {
                    board[i][j] = 8;
                }
                if (i == 7 && j == 3) {
                    board[i][j] = 4;
                }
                if (i == 7 && j == 4) {
                    board[i][j] = 1;
                }
                if (i == 7 && j == 5) {
                    board[i][j] = 9;
                }
                if (i == 7 && j == 8) {
                    board[i][j] = 5;
                }
                if (i == 8 && j == 4) {
                    board[i][j] = 8;
                }
                if (i == 8 && j == 7) {
                    board[i][j] = 7;
                }
                if (i == 8 && j == 8) {
                    board[i][j] = 9;
                }
            }
        }
        recurseforSudokuSolution(board,0,0);
    }
    public static void recurseforSudokuSolution(char[][]board,int row,int col)
    {
        boolean isvalid;
        int size=board.length;
        char num;
        if(row==size && col==size)
        {
            for(int i=0;i<board.length;i++)
            {
                for(int j=0;j<board.length;j++)
                {
                    System.out.print(board[i][j]);
                }
            }
            System.out.println();
            return;
        }

        for(int number=1;number<=board.length;number++)
        {
            num=(char)(number+'0');

            if(col == board.length)
            {
                if(row==board.length-1)
                {
                    row=row+1;
                    recurseforSudokuSolution(board,row,col);
                }
                else{
                    row=row+1;
                    col=0;
                    isvalid=isPlaceValid(board,row,col,num);
                    if(isvalid)
                    {
                        placeNumber(board,row,col,num);
                        recurseforSudokuSolution(board,row,col);
                        removeNumber(board,row,col);
                    }
                }
            }
            else
            {
                col=col+1;
                isvalid=isPlaceValid(board,row,col,num);
                if(isvalid)
                {
                    placeNumber(board,row,col,num);
                    recurseforSudokuSolution(board,row,col);
                    removeNumber(board,row,col);
                }
            }

        }

    }

    public static  boolean isPlaceValid(char[][]board,int row, int col,char number)
    {

        for(int i=col;i>=0;i--)
        {
            if(board[row][i] == number)
            {
                return false;
            }
        }

        for(int j=row;j>=0;j--)
        {
            if(board[j][col] == number)
            {
                return false;
            }
        }
        return true;
    }

    public static void placeNumber(char[][]board, int row, int col,char number)
    {
        board[row][col]=number;
    }
    public static void removeNumber(char[][]board, int row, int col)
    {
        board[row][col]='.';
    }
}
