
public class ConnectFour {
    String[][] board = new String[6][7];
    boolean running = true;
    int turn = 0; // player 1 = even, player 2 = odd;

    public ConnectFour() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                board[i][j] = "*";
            }
        }
    }
    public void main() {
        
        printBoard();
        while (running) {
            //join player 1
            //join player 2
            String input = "";
            String piece = "";
            int choice = 0; // Column choice
            boolean valid = false; // Whether a piece was placed
            if (turn % 2 == 0) {
                input = IO.readln(
                    "Player 1 (X) - Choose a column:\n");
                piece = "X";
            } else {
                input = IO.readln(
                    "Player 2 (O) - Choose a column:\n");
                piece = "O";
            }
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Invalid Column");
                continue;
            }
            if (choice < 1 || choice > 7) {
                IO.println("Invalid Column");
                continue;
            }
            for (int i = 5; i >= 0; i--) {
                if (board[i][choice - 1].equals("*")) {
                    board[i][choice - 1] = piece;
                    valid = true;
                    turn++;
                    break;
                }
            }
            if (!valid) {
                IO.println("Invalid Column");
                continue;
            }
            printBoard();
            int won = checkWin(piece);
            if (won == 1) {
                if (piece.equals("X")) {
                    IO.println("Player 1 Wins");
                } else {
                    IO.println("Player 2 Wins");
                }
                running = false;
                break;
            } else if (checkDraw()) {
                IO.println("It's a Draw");
                running = false;
                break;
            }
        }
    }

    public void printBoard() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.print("\n");
        }
    }

    public int checkWin(String piece) { // return 1 if the passed piece wins, else return 0
        //Check rows
        boolean won = true;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 4; j++) {
                won = board[i][j].equals(piece) && board[i][j].equals(board[i][j + 1]) && board[i][j + 1].equals(board[i][j + 2]) && board[i][j + 2].equals(board[i][j + 3]);
                if (won) {
                    return 1;
                }
            }
        }

        //Check columns
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 7; j++) {
                won = board[i][j].equals(piece) && board[i][j].equals(board[i + 1][j]) && board[i + 1][j].equals(board[i + 2][j]) && board[i + 2][j].equals(board[i + 3][j]);
                if (won) {
                    return 1;
                }
            }
        }

        //Check upper right diagonals
        for (int i = 5; i > 2; i--) {
            for (int j = 0; j < 4; j++) {
                won = board[i][j].equals(piece) && board[i][j].equals(board[i - 1][j + 1]) && board[i - 1][j + 1].equals(board[i - 2][j + 2]) && board[i - 2][j + 2].equals(board[i - 3][j + 3]);
                if (won) {
                    return 1;
                }
            }
        }

        //Check upper left diagonals
        for (int i = 5; i > 2; i--) {
            for (int j = 6; j > 2; j--) {
                won = board[i][j].equals(piece) && board[i][j].equals(board[i - 1][j - 1]) && board[i - 1][j - 1].equals(board[i - 2][j - 2]) && board[i - 2][j - 2].equals(board[i - 3][j - 3]);
                if (won) {
                    return 1;
                }
            }
        }
        return 0;
    }
    
    public boolean checkDraw() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j].equals("*")) {
                    return false;
                }
            }
        }
        return true;
    }
}