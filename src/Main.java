import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

class SmsThread extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(10000);
            System.out.println("SMS sent using Thread");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
class EmailThread extends Thread {
    @Override
    public void run() {
        try {
            Thread.sleep(15000);
            System.out.println("Email sent using Thread");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
class SmsThreadRunnable implements Runnable{
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println("SMS sent using Thread");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}

class EmailThreadRunnable implements Runnable{
    @Override
    public void run(){
        try {
            Thread.sleep(3000);
            System.out.println("Email sent using Thread");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
class ETACalculator implements Callable<String>{
    @Override
    public String call() throws Exception {
        return "ETA : 20 min";
    }
}


public class Main {
    public static void main(String[] args) throws InterruptedException {
        SmsThread smsThread = new SmsThread();

        EmailThread emailThread = new EmailThread();
        FutureTask<String> etaCalculator = new FutureTask<>(new ETACalculator());
        Thread etaThread = new Thread(etaCalculator);
        smsThread.start();
        System.out.println("Task SMS ON GOING");
        emailThread.start();
        System.out.println("Task EMAIL ON GOING");
        etaThread.start();
        System.out.println("Task ETA ON Going");


        try {

            smsThread.join();
            System.out.println("Task SMS completed");
            emailThread.join();
            System.out.println("Task Email completed");
            System.out.println(etaCalculator.get());
            etaThread.join();

            System.out.println("Task ETA completed");


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}