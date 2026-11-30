import java.io.Serializable;
public class Packet implements Serializable {
    public int type; // 0 means no response needed, 1 means response needed
    public String message;
    public String[][] board;

    public Packet(int type, String message) {
        this.type = type;
        this.message = message;
    }

    public Packet(int type, String[][] board) {
        this.type = type;
        this.board = board;
    }
}