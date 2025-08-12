package Backtracking;

import java.util.Scanner;

public class Q4_2 {
    public static boolean isSafe(char board[][],int row,int col){
        //Vertical check
        for(int i=row-1; i>=0; i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //Left diagonal
        for(int i=row-1,j=col-1; i>=0 && j>=0; i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //Right diagonal
        for(int i=row-1,j=col+1; i>=0 && j<board.length; i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    public static boolean nQueens(char board[][],int row){
        if(row==board.length){
            return true;
        }
        for (int j=0; j<board.length; j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                if(nQueens(board,row+1)){
                    return true;
                }
                board[row][j]='x';
            }
        }
        return false;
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
        boolean ans=nQueens(board,0);
        if(ans){
            System.out.println("Solution exist");
        }else{
            System.out.println("Solution does not exist");
        }
    }
}
