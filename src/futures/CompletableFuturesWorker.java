package futures;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;

public class CompletableFuturesWorker {
    private ExecutorService executorService;
    public CompletableFuturesWorker(ExecutorService executorService) {
        this.executorService = executorService;
    }

    public CompletableFuture<Integer> doWorkAsync() {
        return CompletableFuture.supplyAsync(new Supplier<Integer>() {
            @Override
            public Integer get() {
                Random random = new Random();

                int sleepMillis = random.nextInt(4000) + 1000;
                try {
                    Thread.sleep(sleepMillis);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(e);
                }

                return random.nextInt(90) + 10;
            }
        }, executorService);
    }
}
