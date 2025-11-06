import java.text.SimpleDateFormat;
import java.util.Date;

// Logger class — Singleton Pattern ensures only ONE instance exists
class Logger {
    private static Logger instance; // Static reference of the single Logger object
    private Logger() {} // Private constructor — prevents creating object using 'new'

    public static Logger getInstance() {
        if (instance == null) { // Create only when needed (Lazy initialization)
            instance = new Logger();
        }
        return instance;
    }

    // Method to print logs with a timestamp
    public void log(String message) {
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        System.out.println("[" + time + "] " + message);
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        Logger log1 = Logger.getInstance();
        Logger log2 = Logger.getInstance();

        log1.log("First message logged");
        log2.log("Second message logged");

        System.out.println("Same Logger Instance? " + (log1 == log2));
    }
}
