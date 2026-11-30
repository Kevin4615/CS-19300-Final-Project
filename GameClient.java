import java.net.Socket;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;

public class GameClient {
    private static int RESPONSE_TIMEOUT_MS = 5000;
    static int port;
    static String host;
    static Packet p;
    public static void main(String[] args) {
        // Give the option to connect to another machine, if no address is given defaults to localhost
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

        // Set up the client
        try (Socket socket = new Socket(host, port);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream())
        ) {
            socket.setSoTimeout(RESPONSE_TIMEOUT_MS + 5000);
            System.out.println("Connected to Server");
            out.flush();

            while (true) {
                // Block for RESPONSE_TIMEOUT_MS + 5000 ms, 5 seconds as a buffer for the server;
                p = (Packet)in.readObject();
               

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
                    // Print the board
                    for (int i = 0; i < 6; i++) {
                        for (int j = 0; j < 7; j++) {
                            System.out.print(p.board[i][j] + " ");
                        }
                        System.out.print("\n");
                    }
                } else if (p.type == -1) {
                    System.out.println(p.message);
                    return;
                } else if (p.type == 10) { 
                    RESPONSE_TIMEOUT_MS = Integer.parseInt(p.message);
                    socket.setSoTimeout(RESPONSE_TIMEOUT_MS);
                }
            }
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
    }

}