package callback;

import java.util.ArrayList;

public class OldStyleLambdaCallbackMain {
    final Object lock = new Object();
    int numResults = 2;
    ArrayList<Integer> results;
    public OldStyleLambdaCallbackMain() {
        results = new ArrayList<>();
    }

    public void start() {
        System.out.println("Old Style Callback with Lambda");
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
        OldStyleWorker workerAsync1 = new OldStyleWorker();
        OldStyleWorker workerAsync2 = new OldStyleWorker();

        // interface Callback only has one method
        // interface method onComplete(int num) can be inferred
        // this is the same thing as override with onComplete(int num)
        // variable before -> is the parameter passed into onComplete() from the caller
        workerAsync1.doAsyncWork(num -> {
            System.out.println("Async Worker 1 onComplete() called. Result: " + num);
            boolean finished = submit(num);
            if(finished) {
                int total = combineAsyncResults();
                callback.onComplete(total);
            }
        });

        workerAsync2.doAsyncWork(num -> {
            System.out.println("Async Worker 2 onComplete() called. Result: " + num);
            boolean finished = submit(num);
            if(finished) {
                int total = combineAsyncResults();
                callback.onComplete(total);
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
