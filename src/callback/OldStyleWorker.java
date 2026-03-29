package callback;

import java.util.ArrayList;
import java.util.Random;

public class OldStyleWorker {

    public OldStyleWorker() {
    }

    public void doWork(OldStyleCallback callback) {
        System.out.println("Starting to do work...");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        callback.onComplete(25);
    }

    public void doAsyncWork(OldStyleCallback callback) {
        System.out.println("Starting to do Async work...");


        new Thread(new Runnable() {
            @Override
            public void run() {
                Random random = new Random();
                // random time between 1 and 10 seconds
                int randomNumber = random.nextInt(10000-1000) + 1000;
                try {
                    Thread.sleep(randomNumber);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                int randomResult = random.nextInt(100 - 10) + 10;

                callback.onComplete(randomResult);
            }
        }).start();
    }
}
