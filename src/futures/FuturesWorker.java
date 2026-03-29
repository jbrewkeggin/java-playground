package futures;

import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class FuturesWorker {
    private final ExecutorService executor;

    public FuturesWorker(ExecutorService executor) {
        this.executor = executor;
    }

    public Future<Integer> doAsyncWork() {
        return executor.submit(new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                Random random = new Random();

                int sleepMillis = random.nextInt(4000) + 1000;
                Thread.sleep(sleepMillis);

                return random.nextInt(90) + 10;
            }
        });
    }
}
