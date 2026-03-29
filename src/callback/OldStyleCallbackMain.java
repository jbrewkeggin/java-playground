package callback;

import java.util.ArrayList;
import java.util.function.BiConsumer;

public class OldStyleCallbackMain {
    final Object lock = new Object();
    int numResults = 2;
    ArrayList<Integer> results;
    public OldStyleCallbackMain() {
        results = new ArrayList<>();
    }

    public void start() {
        System.out.println("Old Style Callback");
        /*
         * Create Callback interface
         *  1. Pass Callback into a method
         *  2. Pass implementation of method call into another function
         *     call callback in 1
        */
        OldStyleWorker worker1 = new OldStyleWorker();

        // Scenario: I want to do some computation in another thread and then be informed (called back) here, in this class
        worker1.doWork(new OldStyleCallback() {
            @Override
            public void onComplete(int num) {
                System.out.println("onComplete() called.  Result: " + num);
            }
        });
    }

    public void startAsync(OldStyleCallback callback) {
        System.out.println("Old Style Callback with Async workers");
        OldStyleWorker workerAsync1 = new OldStyleWorker();
        OldStyleWorker workerAsync2 = new OldStyleWorker();

        workerAsync1.doAsyncWork(new OldStyleCallback() {

            @Override
            public void onComplete(int num) {
                System.out.println("Async Worker 1 onComplete() called. Result: " + num);
                boolean finished = submit(num);
                if(finished) {
                    int total = combineAsyncResults();
                    callback.onComplete(total);
                }
            }
        });

        workerAsync2.doAsyncWork(new OldStyleCallback() {

            @Override
            public void onComplete(int num) {
                System.out.println("Async Worker 2 onComplete() called. Result: " + num);
                boolean finished = submit(num);
                if(finished) {
                    int total = combineAsyncResults();
                    callback.onComplete(total);
                }
            }
        });
    }

    public void startAsync(BiConsumer<Integer, Integer> combinerMain) {
        System.out.println("Old Style Callback using BiConsumer");
        OldStyleWorker workerAsync1 = new OldStyleWorker();
        OldStyleWorker workerAsync2 = new OldStyleWorker();

        workerAsync1.doAsyncWork(num -> {
            System.out.println("Async Worker 1 onComplete() called. Result: " + num);
            boolean finished = submit(num);
            if(finished) {
                combinerMain.accept(results.get(0), results.get(1));
            }
        });

        workerAsync2.doAsyncWork(num -> {
            System.out.println("Async Worker 2 onComplete() called. Result: " + num);
            boolean finished = submit(num);
            if(finished) {
                combinerMain.accept(results.get(0), results.get(1));
            }
        });
    }

    private boolean submit(int num) {
        synchronized (lock) {
            results.add(num);
        }
        return results.size() == numResults;
    }

    public int combineAsyncResults() {
        System.out.println("Results finished.  Combining for total...");
        int total = 0;
        for(int result : results) {
            total += result;
        }
        return total;
    }
}
