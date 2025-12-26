
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };
        char currentPlayer = 'X';
        Scanner input = new Scanner(System.in);
        while (true) {
            printBoard(board);
            System.out.println("Player " + currentPlayer + ", enter row and column (0-2):");
            int row = input.nextInt();
            int col = input.nextInt();
            if (board[row][col] == '-') {
                board[row][col] = currentPlayer;
                if (checkWin(board, currentPlayer)) {
                    printBoard(board);
                    System.out.println("Player " + currentPlayer + " wins!");
                    break;
                }else if (isBoardFull(board)){
                    printBoard(board);
                    System.out.println("It's draw");
                    break;
                }
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            } else {
                System.out.println("This spot is taken. Try again.");
            }
        }
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean checkWin(char[][] b, char p) {
        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == p && b[i][1] == p && b[i][2] == p) ||
                    (b[0][i] == p && b[1][i] == p && b[2][i] == p)) {
                return true;
            }
        }
        if ((b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
                (b[0][2] == p && b[1][1] == p && b[2][0] == p)) {
            return true;
        }
        return false;
    }
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}
