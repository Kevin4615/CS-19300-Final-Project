import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class GameServer {
    static int port;
    public static void main(String[] args) {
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
            PrintWriter out1 = new PrintWriter(client1.getOutputStream(), true);
            BufferedReader in1 = new BufferedReader(new InputStreamReader(client1.getInputStream()));
        
            Socket client2 = server.accept();
            PrintWriter out2 = new PrintWriter(client2.getOutputStream(), true);
            BufferedReader in2 = new BufferedReader(new InputStreamReader(client2.getInputStream()))
        ) {
            System.out.println("Both Players Connected");
            out1.println("You are Player 1 (X)");
            out2.println("You are Player 2 (O)");

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}