package Backtracking;

import java.util.Scanner;

public class Q4_1 {
    public static boolean isSafe(char board[][],int row,int col){
        //Vertical check
        for(int i=row-1; i>=0; i--){
           if(board[i][col]=='Q'){
               return false;
           }
        }
        //left diagonal
        for(int i=row-1,j=col-1; i>=0 && j>=0; i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //right diagonal
        for(int i=row-1,j=col+1; i>=0 && j<board.length; i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    public static void nQueens(char board[][],int row){
        //Base Case
        if(row==board.length){
            printBoard(board);
            return;
        }
        for (int j=0; j<board.length; j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                nQueens(board,row+1);
                board[row][j]='x';
            }
        }
    }
    public static void printBoard(char board[][]){
        for(int i=0; i<board.length; i++){
            for (int j=0; j<board.length; j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();
        char board[][]=new char[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]='x';
            }
        }
        nQueens(board,0);
    }
}
