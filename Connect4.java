
import java.util.Scanner;

public class Connect4 {

    private char[][] board = new char[6][7];
    private char currentPlayer = 'X';
    private char winningPlayer = ' ';
    private boolean draw = false;

    public Connect4() {
        newBoard();
    }

    // Initialize the board
    public void newBoard() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                board[row][col] = '-';
            }
        }
    }

    // Display the game board
    public void displayBoard() {
        System.out.println("\n 1 2 3 4 5 6 7");

        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                System.out.print(" " + board[row][col]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // Validate the selected column
    public boolean validInput(int column) {
        return column >= 1 && column <= 7
                && board[0][column - 1] == '-';
    }

    // Find the next available position
    public int getNextAvailableSlot(int column) {
        for (int row = 5; row >= 0; row--) {
            if (board[row][column] == '-') {
                return row;
            }
        }
        return -1;
    }

    // Place the player's piece
    public void placePiece(int column) {
        int row = getNextAvailableSlot(column);
        if (row != -1) {
            board[row][column] = currentPlayer;
        }
    }

    // Switch the current player
    public void swapTurn() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Check vertical winner
    public boolean checkVerticalWinner() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 7; col++) {
                if (board[row][col] != '-'
                        && board[row][col] == board[row + 1][col]
                        && board[row][col] == board[row + 2][col]
                        && board[row][col] == board[row + 3][col]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Check horizontal winner
    public boolean checkHorizontalWinner() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != '-'
                        && board[row][col] == board[row][col + 1]
                        && board[row][col] == board[row][col + 2]
                        && board[row][col] == board[row][col + 3]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Check diagonal from top-left to bottom-right
    public boolean checkLeftDiagonalWinner() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != '-'
                        && board[row][col] == board[row + 1][col + 1]
                        && board[row][col] == board[row + 2][col + 2]
                        && board[row][col] == board[row + 3][col + 3]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Check diagonal from top-right to bottom-left
    public boolean checkRightDiagonalWinner() {
        for (int row = 0; row < 3; row++) {
            for (int col = 3; col < 7; col++) {
                if (board[row][col] != '-'
                        && board[row][col] == board[row + 1][col - 1]
                        && board[row][col] == board[row + 2][col - 2]
                        && board[row][col] == board[row + 3][col - 3]) {
                    return true;
                }
            }
        }
        return false;
    }

    // Check all winning conditions
    public boolean checkWinningPlayer() {
        return checkVerticalWinner()
                || checkHorizontalWinner()
                || checkLeftDiagonalWinner()
                || checkRightDiagonalWinner();
    }

    // Check whether the board is full
    public boolean isBoardFull() {
        for (int col = 0; col < 7; col++) {
            if (board[0][col] == '-') {
                return false;
            }
        }
        return true;
    }

    // Check for a draw
    public void checkForDraw() {
        if (isBoardFull() && !checkWinningPlayer()) {
            draw = true;
        }
    }

    // Display the final result
    public void displayWinner() {
        if (winningPlayer != ' ') {
            System.out.println("Congratulations! Player "
                    + winningPlayer + " wins!");
        } else if (draw) {
            System.out.println("Game ended in a draw!");
        }
    }

    // Main game logic
    public void playGame() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CONNECT FOUR GAME =====");
        System.out.println("Player X vs Player O");
        System.out.println("Connect four pieces to win!");

        while (winningPlayer == ' ' && !draw) {
            displayBoard();

            System.out.println("Player " + currentPlayer
                    + ", select a column (1-7):");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            int column = sc.nextInt();

            if (!validInput(column)) {
                System.out.println(
                        "Invalid column! Choose an available column (1-7).");
                continue;
            }

            placePiece(column - 1);

            if (checkWinningPlayer()) {
                winningPlayer = currentPlayer;
            } else {
                checkForDraw();

                if (!draw) {
                    swapTurn();
                }
            }
        }

        displayBoard();
        displayWinner();

        sc.close();
    }

    // Main method
    public static void main(String[] args) {
        Connect4 game = new Connect4();
        game.playGame();
    }
}
