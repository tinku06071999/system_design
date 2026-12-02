//package Practice.TicTacToi;
//
//public class Board {
//    private int size = 0;
//    private int [][] board;
//    public Board(int size) {
//        this.size = size;
//        this.board = new int[size][size];
//    }
//
//    public int getSize() {
//        return size;
//    }
//
//    public int[][] getBoard() {
//        return board;
//    }
//
//    public void setSize(int size) {
//        this.size = size;
//    }
//
//    public void setBoard(int[][] board) {
//        this.board = board;
//    }
//    public boolean setMoves(int row, int column, char pieceType) {
//       try {
//           if (board[row][column] == 0) {
//               this.board[row][column] = pieceType == 'X' ? 1 : 2;
//               return true;
//           } else {
//               System.out.println("Invalid move,  you cant modify again the previous move! try again.");
//               return false;
//           }
//       }catch (ArrayIndexOutOfBoundsException e) {
//           System.out.println("Invalid move, you cant move out of board! please try again");
//           return false;
//       }
//    }
//    public void printBoard() {
//        for (int i = 0; i < size; i++) {
//            for (int j = 0; j < size; j++) {
//                System.out.print(board[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//    // board is int[][] where 0 = empty, 1 = Player 1, 2 = Player 2
//    public boolean checkWin(int row, int col, int playerNumber) {
//        boolean rowMatch = true;
//        boolean colMatch = true;
//        boolean diagMatch = true;
//        boolean antiDiagMatch = true;
//
//        // 1. Check the entire row and column of the move
//        for (int i = 0; i < size; i++) {
//            if (board[row][i] != playerNumber) {
//                rowMatch = false;
//            }
//            if (board[i][col] != playerNumber) {
//                colMatch = false;
//            }
//        }
//
//        // 2. Check main diagonal (\)
//        if (row == col) {
//            for (int i = 0; i < size; i++) {
//                if (board[i][i] != playerNumber) {
//                    diagMatch = false;
//                    break;
//                }
//            }
//        } else {
//            diagMatch = false;
//        }
//
//        // 3. Check anti-diagonal (/)
//        if (row + col == size - 1) {
//            for (int i = 0; i < size; i++) {
//                if (board[i][size - 1 - i] != playerNumber) {
//                    antiDiagMatch = false;
//                    break;
//                }
//            }
//        } else {
//            antiDiagMatch = false;
//        }
//
//        // Returns true if ANY of the 4 lines has all 1s (or all 2s)
//        return rowMatch || colMatch || diagMatch || antiDiagMatch;
//    }
//
//
//}


// a better version after doing style

package Practice.TicTacToi;

public class Board {
    private int size;
    private int[][] board;

    // ANSI color codes for console styling
    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GRAY = "\u001B[90m";
    private static final String BOLD = "\u001B[1m";

    public Board(int size) {
        this.size = size;
        this.board = new int[size][size];
    }

    public int getSize() {
        return size;
    }

    public int[][] getBoard() {
        return board;
    }

    public boolean setMoves(int row, int column, char pieceType) {
        if (row < 0 || row >= size || column < 0 || column >= size) {
            System.out.println("\u001B[31m✖ Out of bounds! Pick numbers between 0 and " + (size - 1) + ".\u001B[0m");
            return false;
        }
        if (board[row][column] != 0) {
            System.out.println("\u001B[31m✖ Cell already taken! Try another spot.\u001B[0m");
            return false;
        }
        this.board[row][column] = (pieceType == 'X') ? 1 : 2;
        return true;
    }

    public void printBoard() {
        System.out.println();

        // 1. Print Column Headers (0, 1, 2...)
        System.out.print("    ");
        for (int j = 0; j < size; j++) {
            System.out.print(GRAY + " " + j + "  " + RESET);
        }
        System.out.println();

        // 2. Print Top Border
        printHorizontalBorder("┌", "┬", "┐");

        // 3. Print Rows & Cell Values
        for (int i = 0; i < size; i++) {
            System.out.print(GRAY + " " + i + " " + RESET + "│");
            for (int j = 0; j < size; j++) {
                System.out.print(" " + formatCell(board[i][j]) + " │");
            }
            System.out.println();

            // Print Middle Divider or Bottom Border
            if (i < size - 1) {
                printHorizontalBorder("├", "┼", "┤");
            } else {
                printHorizontalBorder("└", "┴", "┘");
            }
        }
        System.out.println();
    }

    private void printHorizontalBorder(String left, String mid, String right) {
        System.out.print("   " + left);
        for (int j = 0; j < size; j++) {
            System.out.print("───");
            System.out.print(j < size - 1 ? mid : right);
        }
        System.out.println();
    }

    private String formatCell(int value) {
        if (value == 1) {
            return BOLD + CYAN + "X" + RESET;
        } else if (value == 2) {
            return BOLD + YELLOW + "O" + RESET;
        }
        return " ";
    }

    // Keep your existing checkWin() method below...
    public boolean checkWin(int row, int col, int playerNumber) {
        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diagMatch = true;
        boolean antiDiagMatch = true;

        for (int i = 0; i < size; i++) {
            if (board[row][i] != playerNumber) rowMatch = false;
            if (board[i][col] != playerNumber) colMatch = false;
        }

        if (row == col) {
            for (int i = 0; i < size; i++) {
                if (board[i][i] != playerNumber) {
                    diagMatch = false;
                    break;
                }
            }
        } else {
            diagMatch = false;
        }

        if (row + col == size - 1) {
            for (int i = 0; i < size; i++) {
                if (board[i][size - 1 - i] != playerNumber) {
                    antiDiagMatch = false;
                    break;
                }
            }
        } else {
            antiDiagMatch = false;
        }

        return rowMatch || colMatch || diagMatch || antiDiagMatch;
    }
}

