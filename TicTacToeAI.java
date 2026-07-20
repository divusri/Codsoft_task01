import java.util.Scanner;

public class TicTacToeAI {

    static char[][] board = {
        {'1','2','3'},
        {'4','5','6'},
        {'7','8','9'}
    };

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== TIC TAC TOE AI =====");

        printBoard();

        while (true) {

            // Player X move
            playerMove();
            printBoard();

            if (checkWinner('X')) {
                printBoard();
                System.out.println("You Win!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println("Draw!");
                break;
            }

            // AI O move
            aiMove();
            printBoard();

            if (checkWinner('O')) {
                printBoard();
                System.out.println("AI Wins!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println("Draw!");
                break;
            }
        }
    }


    // Print board
    static void printBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);

            if (i < 2)
                System.out.println("--+---+--");
        }

        System.out.println();
    }


    // Player move
    static void playerMove() {

        System.out.print("Enter position (1-9): ");
        int pos = sc.nextInt();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == (char)(pos + '0')) {
                    board[i][j] = 'X';
                    return;
                }
            }
        }

        System.out.println("Invalid move!");
        playerMove();
    }


    // AI move
    static void aiMove() {

        System.out.println("AI thinking...");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' && board[i][j] != 'O') {

                    board[i][j] = 'O';
                    return;
                }
            }
        }
    }


    // Check winner
    static boolean checkWinner(char p) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == p &&
                board[i][1] == p &&
                board[i][2] == p)
                return true;


            if (board[0][i] == p &&
                board[1][i] == p &&
                board[2][i] == p)
                return true;
        }


        if (board[0][0] == p &&
            board[1][1] == p &&
            board[2][2] == p)
            return true;


        if (board[0][2] == p &&
            board[1][1] == p &&
            board[2][0] == p)
            return true;


        return false;
    }


    // Check draw
    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' && board[i][j] != 'O')
                    return false;
            }
        }

        return true;
    }
}