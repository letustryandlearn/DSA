package DAY9;

public class VirtualThreadTest {

    public static void main(String[] args) {
        Runnable task = () -> {
            System.out.println("Running in virtual thread: " + Thread.currentThread());
        };

       // Thread thread = Thread.ofVirtual().start(task);
    }
    
}
