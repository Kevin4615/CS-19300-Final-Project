import java.io.Serializable;
public class Packet implements Serializable {
    
    // type 0 = no response needed
    // type 1 = response needed
    // type 2 = passing a 2D array
    // type -1 = close the connection
    // type 10 = response time change

    public int type;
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