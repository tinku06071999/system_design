package Practice.TicTacToi;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Tic Tac Toe Game");
        Player Tinku = new Player("Tinku", new PlayingPiece('X'));
        Player komal = new Player("Komal", new PlayingPiece('O'));
        Game game = new Game(Tinku, komal);
        System.out.println("Enter the size of the board");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        game.startGame(size);

    }
}
