package futures;

import java.util.concurrent.*;
import java.util.function.Consumer;

public class FuturesMain {
    ExecutorService executorServiceFuture;
    ExecutorService executorServiceCompletableFuture;
    public FuturesMain() {
        executorServiceFuture = Executors.newFixedThreadPool(3);
        executorServiceCompletableFuture = Executors.newFixedThreadPool(3);
    }

    public void startFutureDemo() {
        FuturesWorker futuresWorker = new FuturesWorker(executorServiceFuture);
        Future<Integer> futuresWorker1 = futuresWorker.doAsyncWork();
        Future<Integer> futuresWorker2 = futuresWorker.doAsyncWork();
        Future<Integer> futuresWorker3 = futuresWorker.doAsyncWork();

        System.out.println("Future async workers started.  Getting result.");
        try {
            int total = futuresWorker1.get() + futuresWorker2.get() + futuresWorker3.get();
            System.out.println("Future async Total: " + total);
        } catch (CancellationException | ExecutionException | InterruptedException e) {
            System.out.println("Exception thrown in futuresWorker: " + e.getMessage());
        }
    }

    public void startCompletableFutureDemo() {
        CompletableFuturesWorker completableFuturesWorker = new CompletableFuturesWorker(executorServiceCompletableFuture);

        CompletableFuture<Integer> completableFuture1 = completableFuturesWorker.doWorkAsync();
        CompletableFuture<Integer> completableFuture2 = completableFuturesWorker.doWorkAsync();
        CompletableFuture<Integer> completableFuture3 = completableFuturesWorker.doWorkAsync();

        System.out.println("CompletableFuture async workers started.  Getting result.");
        completableFuture1
                .thenCombine(completableFuture2, Integer::sum)
                .thenCombine(completableFuture3, Integer::sum)   // combine just takes a BiFunction interface.  Takes 2 inputs, returns result
                .thenAccept(new Consumer<Integer>() {
                    @Override
                    public void accept(Integer total) {
                        System.out.println("Completable future async total: " + total);
                    }
                }).join();
    }

    public void shutdown() {
        executorServiceFuture.shutdown();
        executorServiceCompletableFuture.shutdown();
    }
}
