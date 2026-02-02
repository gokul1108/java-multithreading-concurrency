import java.util.concurrent.*;


class EmailService {
    private static final ExecutorService executor = Executors.newFixedThreadPool(10); // Thread pool with 10 threads

    public static void sendEmail(String recipient) {
        //execute method which expects Runnable instance to run so the lambda, its type is decided by the context (target functional interface)
        executor.execute(() -> {
            System.out.println("Sending email to " + recipient + " on " + Thread.currentThread().getName());
            try {

                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Email sent to " + recipient);
        });
    }

    //  sending multiple emails
    public static void main(String[] args) {

        for (int i = 1; i <= 25; i++) {
            sendEmail("user" + i + "@gmail.com");  // Send email to 1000 users
        }
        executor.shutdown();  //  shut down the executor
    }
}
