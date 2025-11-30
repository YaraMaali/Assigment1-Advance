import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConnectionPool {
    //Supports up to 10 reusable connections
private static final int MAX_NUM_OF_CONNECTIONS = 10;
private static BlockingQueue<Connection> poolCon = null;
public ConnectionPool() {
    poolCon = new ArrayBlockingQueue<>(MAX_NUM_OF_CONNECTIONS);
    for (int c = 0; c < MAX_NUM_OF_CONNECTIONS; c++) {
        poolCon.add(new Connection("connection->"+c));
    }
}
    //acquire() returns an available connection (and blocks or queues if none are available)
    public Connection acquire() {
        try {
            return poolCon.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Acquire interrupted", e);
        }
    }
    //release()
    public static void release(Connection connection) {
        if (connection == null) return;

        try {
            poolCon.put(connection);  // blocks if queue is full (should not happen)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Release interrupted", e);
        }
    }
}
