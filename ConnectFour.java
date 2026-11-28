import java.util.ArrayList;
public class ConnectFour {
    String[][] board = new String[6][7];
    public void main() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                board[i][j] = "* ";
            }
        }

    }

    public void printBoard() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(board[i][j]);
            }
            System.out.print("\n");
        }
    }
}