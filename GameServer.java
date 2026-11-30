import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class GameServer {
    static int port;
    public static void main(String[] args) {
        try {
            if (args.length < 1) {
                System.out.println("Enter a valid port number");
                return;
            }
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException ne) {
                System.out.println(args[0]);
                System.out.println("Enter a valid port number");
                return;
            }
            try (
                ServerSocket server = new ServerSocket(port);
                Socket client1 = server.accept();
                ObjectOutputStream out1 = new ObjectOutputStream(client1.getOutputStream());
                ObjectInputStream in1 = new ObjectInputStream(client1.getInputStream());
            
                Socket client2 = server.accept();
                ObjectOutputStream out2 = new ObjectOutputStream(client2.getOutputStream());
                ObjectInputStream in2 = new ObjectInputStream(client2.getInputStream());
            ) {
                System.out.println("Both Players Connected");
                out1.flush();
                out2.flush();
                send(out1, 0, "You are Player 1(X)");
                send(out2, 0, "You are Player 2(O)");


                ConnectFour game = new ConnectFour();
                send(out1, 2, game.board);
                send(out2, 2, game.board);
                while(game.running) {
                    String input = "";
                    String piece = "";
                    int choice = 0; // Column choice
                    boolean valid = false; // Whether a piece was placed
                    Packet p = null;
                    if (game.turn % 2 == 0) {
                        send(out1, 1, "Player 1 (X) - Choose a column:\n");
                        p = (Packet)in1.readObject();
                        piece = "X";
                    } else {
                        send(out2, 1, "Player 2 (O) - Choose a column:\n");
                        p = (Packet)in2.readObject();
                        piece = "O";
                    }
                    try {
                        choice = Integer.parseInt(p.message);
                    } catch (NumberFormatException e) {
                        if (game.turn % 2 == 0) {
                            send(out1, 0, "Invalid Column");
                        } else {
                            send(out2, 0, "Invalid Column");
                        }
                        continue;
                    }
                    if (choice < 1 || choice > 7) {
                        if (game.turn % 2 == 0) {
                            send(out1, 0, "Invalid Column");
                        } else {
                            send(out2, 0, "Invalid Column");
                        }
                        continue;
                    }
                    for (int i = 5; i >= 0; i--) {
                        if (game.board[i][choice - 1].equals("*")) {
                            game.board[i][choice - 1] = piece;
                            valid = true;
                            game.turn++;
                            break;
                        }
                    }
                    if (!valid) {
                        IO.println("Invalid Column");
                        continue;
                    }
                    send(out1, 2, game.board);
                    send(out2, 2, game.board);
                    int won = game.checkWin(piece);
                    if (won == 1) {
                        if (piece.equals("X")) {
                            send(out1, -1, "You Win");
                            send(out2, -1, "You Lose");
                        } else {
                            send(out1, -1, "You Lose");
                            send(out2, -1, "You Win");
                        }
                        game.running = false;
                        break;
                    } else if (game.checkDraw()) {
                        send(out1, -1, "It's a Draw");
                        send(out2, -1, "It's a Draw");
                        game.running = false;
                        break;
                    }
                }

            } catch (IOException e) {
                System.err.println("Server error: " + e.getMessage());
            }
        } catch (Exception ee) {

        }
    }


    public static void send(ObjectOutputStream oos, int type, String message) {
        try {
            Packet packet = new Packet(type, message);
            oos.writeObject(packet);
            oos.flush();
        } catch (Exception e) {
            return;
        }
    }

    public static void send(ObjectOutputStream oos, int type, String[][] board) {
        try {
            Packet packet = new Packet(type, board);
            oos.reset();
            oos.writeObject(packet);
            oos.flush();
        } catch (Exception e) {
            return;
        }
    }
}