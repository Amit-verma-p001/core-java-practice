package projects;

import java.util.Scanner;

public class tectaktoe {
  public static void main(String[] args) {
    char[][] board = new char[3][3];



    for(int i = 0; i<board.length;i++){
        for(int j=0;j<board[i].length;j++ ){
            board[i][j]=' ';
        }
    }

    char player = 'X';
    boolean gameOver = false;


    Scanner sc = new Scanner(System.in);
    while (!gameOver) {
        printBoard(board);
        System.out.print("Player "+player+" Enter :");
        int i= sc.nextInt();
        int j = sc.nextInt();

        if (board[i][j]==' ') {
            //place element
            board[i][j]=player; // 0 or X
            gameOver=haveWin(board, player);
                  if (gameOver) {
                        System.out.println("Player "+player +" has won is:"); 
                  }else{
                    player = (player=='X') ? 'O': 'X'; 
                    // if (player=='X') {
                    //     player='O';
                    // }
                    // else{
                    //    player='X'; 
                    // }
                  }
        }
        else{
            System.out.println("Invalid move .try again");
        }
    }
    printBoard(board);
  }

  private static boolean haveWin(char[][] board, char player) {
    // check the row
 for(int i = 0; i<board.length;i++){
    if(board[i][0]==player && board[i][1]==player && board[i][2]==player){
        return true;
    }
    }
    // check the column
    for(int j = 0; j<board[0].length;j++){
    if(board[0][j]==player && board[1][j]==player && board[2][j]==player){
        return true;
    }
    }
 
    if(board[0][0]==player && board[1][1]==player && board[2][2]==player){
        return true;
    }

    if(board[0][2]==player && board[1][1]==player && board[2][0]==player){
        return true;
    }
return false;
    
}

  public static void printBoard(char[][] board) {
 for(int i = 0; i<board.length;i++){
        for(int j=0;j<board[i].length;j++ ){
           System.out.print(board[i][j]+ "| ");
        }
           System.out.println();
    }
  }


  }  

