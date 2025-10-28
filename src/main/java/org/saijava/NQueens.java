package org.saijava;

import java.util.ArrayList;

//import static jdk.internal.jrtfs.JrtFileAttributeView.AttrID.size;


public class NQueens {
    static int nqw;
    public static void main(String args[])
    {int n;
     n=totalNQueens(4);
     System.out.println("no of Queens "+n);
    }
    public static int totalNQueens(int n)
    {

        // ArrayList<ArrayList<Character>> board = new ArrayList<ArrayList<Character>>();
        char[][] board = new char[n][n];
        int size=n;

        for(int i=0;i<size;i++)
        {
            for(int j=0;j<size;j++)
            {
                board[i][j] = 'X';
                //System.out.print(board[i][j]);
            }
            //System.out.println();
        }
        recursefortotalNQueens(board,n,0,0);
        return nqw;
    }

    public static void  printBoard(char[][] board,int size)
    {
        for(int i=0;i<size;i++)
        {
            for(int j=0;j<size;j++)
            {
//                board[i][j] = 'X';
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void recursefortotalNQueens(char[][] board,int size,int row,int col)
    {

        boolean issafe;
        if(row==size)
        {   nqw++;
            printBoard(board,size);
            return ;
        }
         for(col=0;col<size;col++)
         {
             issafe=isPlaceSafe(row,col,board);
             if(issafe)
             {
                 placeQueen(row,col,board);
                 recursefortotalNQueens(board,size,row+1,col);
                 removeQueen(row, col, board);
             }
         }

    }
    public static boolean isPlaceSafe(int row,int col,char[][] board)
    {
        int k=0,l=0,m=0,n=board.length-1;
        int size=n;
        char q = 'Q';


        //checks veritcally
        for(int i=0;i<=size;i++)
        {

          if(board[i][col] == q)
          {
              return false;
          }
        }
        //checks Horizontally
        for(int i=0;i<=size;i++)
        {

            if(board[row][i] == q)
            {
                return false;
            }
        }
        //check to left upper diagonal.
        k=row;
        l=col;
        //while((k>=0 &&k<=size-1) && (l>=0&& l<=size-1))
         while(k>=0 && l>=0)
         {
             if (board[k][l] == q)
             {
                 return false;
             }
             k--;
             l--;
         }

        //check to right upper diagonal.
        k=row;
        l=col;
        //while((k>=0 &&k<=size-1) && (l>=0 && l<=size-1))
        while(k>=0 && l<=size)
        {

            if (board[k][l] == q)
            {
                return false;
            }
            k--;
            l++;
        }
        //check to rightlower diagonal.
        k=row;
        l=col;
        //while((k>=0 &&k<=size-1) && (l>=0 && l<=size-1))
        while(k<=size-1 && l<=size)
        {
            if (board[k][l] == q)
            {
                return false;
            }
            k++;
            l++;
        }
        //check to left lower diagonal.
        k=row;
        l=col;
        //while((k>=0 &&k<=size-1) && (l>=0 && l<=size-1))
        while(k<=size && l>=0)
        {
            if (board[k][l] == q)
            {
                return false;
            }
            k++;
            l--;
        }
        return true;
    }
    public static void placeQueen(int row,int col,char[][] board) {

        board[row][col] = 'Q';
    }
    public static void removeQueen(int row,int col,char[][] board)
    {
        board[row][col] = 'X';

    }

}
