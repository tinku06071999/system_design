package Practice.TicTacToi;

import java.util.Scanner;

public class Game {
    private Board board;
    private Player player1;
    private Player player2;
    Scanner sc = new Scanner(System.in);

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }
    public void startGame(int size) {
        board = new Board(size);
        playGame();
    }
    public void playGame() {
        boolean gameOver = false;
        boolean turnOfPlayer1 = true;
        System.out.println("Game started");
        System.out.println("Player 1: " + player1.getName() + " with piece: " + player1.getPlayingPiece().getPieceType());
        System.out.println("Player 2: " + player2.getName() + " with piece: " + player2.getPlayingPiece().getPieceType());
        // Implement the game logic
        while (!gameOver) {
            if (turnOfPlayer1) {
                System.out.println(player1.getName() + " enter the row and column: ");

                int row = sc.nextInt();
                int column = sc.nextInt();
                boolean setTrue = board.setMoves(row, column, player1.getPlayingPiece().getPieceType());
                board.printBoard();
                if (setTrue) {
                    boolean win = board.checkWin(row, column, 1);
                    if (win) {
                        System.out.println(player1.getName() + " has won the game");
                        gameOver = true;
                        break;
                    }
                    turnOfPlayer1 = false;
                    if(checkDraw()){
                        System.out.println("Game is draw");
                        gameOver = true;
                        break;
                    }
                }


            } else {
                System.out.println(player2.getName() + " enter the row and column: ");
                int row = sc.nextInt();
                int column = sc.nextInt();
                boolean setTrue = board.setMoves(row, column, player2.getPlayingPiece().getPieceType());
                board.printBoard();
                if (setTrue) {
                    boolean win = board.checkWin(row, column, 2);
                    if (win) {
                        System.out.println(player2.getName() + " has won the game");
                        gameOver = true;
                        break;
                    }
                    turnOfPlayer1 = true;
                    if (checkDraw()){
                        System.out.println("Game is draw");
                        gameOver = true;
                        break;
                    }
                }
            }
        }
    }
    public boolean checkDraw(){

        for(int i = 0; i < board.getSize(); i++) {
            for(int j = 0; j < board.getSize(); j++) {
                if(board.getBoard()[i][j] == 0) {
                   return false;
                }
            }
        }
        return true;
    }
}