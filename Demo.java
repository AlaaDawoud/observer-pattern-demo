 public class Demo {
    public static void main(String[] args) {
        MessageBoard board = new MessageBoard();
        Observer alice = new UserListener("Alice");
        Observer bob = new UserListener("Bob");
        board.addObserver(alice);
        board.addObserver(bob);
        board.post("System maintenance at 22:00.");
        board.post("New feature deployed.");
    }
 }