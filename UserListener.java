 public class UserListener implements Observer {
    private final String username;
    public UserListener(String username) {
        this.username = username;
    }
    @Override
    public void update(String message) {
        System.out.println(username + " received: " + message);
    }
 }