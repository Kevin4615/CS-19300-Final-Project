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
// type 0 = no response needed
// type 1 = response needed
// type 2 = passing a 2D array
// type -1 = close the connection
// type 10 = response time change;
public class GameClient {
    private static int RESPONSE_TIMEOUT_MS = 5000;
    static int port;
    static String host;
    static Packet p;
    public static void main(String[] args) {
        if (args.length == 1) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException ne) {
                System.out.println("Enter a valid port");
            }
            host = "localhost";
        } else if (args.length == 2) {
            try {
                port = Integer.parseInt(args[1]);
            } catch (NumberFormatException ne) {
                System.out.println("Enter a valid port");
            }
            host = args[0];
        }

        try (Socket socket = new Socket(host, port);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream())
        ) {
            socket.setSoTimeout(RESPONSE_TIMEOUT_MS);
            System.out.println("Connected to Server");
            out.flush();

            while (true) {
                p = (Packet)in.readObject();
                
                if (p == null) {
                    System.out.println("Something went wrong");
                    System.out.println("Connection closed");
                    return;
                }

                if (p.type == 0) {
                    System.out.print(p.message);
                    continue;
                } else if (p.type == 1) {
                    System.out.print(p.message);
                    String input = IO.readln("");
                    Packet packet = new Packet(0, input);
                    out.writeObject(packet);
                    out.flush();
                } else if (p.type == 2) {
                    for (int i = 0; i < 6; i++) {
                        for (int j = 0; j < 7; j++) {
                            System.out.print(p.board[i][j] + " ");
                        }
                        System.out.print("\n");
                    }
                } else if (p.type == -1) {
                    System.out.println(p.message);
                    return;
                } else if (p.type == 10) { // Add 5 seconds for server to process
                    RESPONSE_TIMEOUT_MS = Integer.parseInt(p.message) + 5000;
                    socket.setSoTimeout(RESPONSE_TIMEOUT_MS);
                }
            }
        } catch (Exception e) {

        }
    }

}