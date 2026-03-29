import callback.OldStyleCallback;
import callback.OldStyleCallbackMain;
import callback.OldStyleLambdaCallbackMain;
import futures.FuturesMain;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        // TODO: Async - old and new style
        //  * futures
        //  * functional interfaces
        //  * callback
        //  inheritence
        //  * lamdas
        //  chaining async events

        // Start with using the old style callback using an interface

        // This demonstrates a synchronous callback

        OldStyleCallbackMain oldStyleCallbackMain = new OldStyleCallbackMain();
        oldStyleCallbackMain.start();

        oldStyleCallbackMain.startAsync(new OldStyleCallback() {
            @Override
            public void onComplete(int num) {
                System.out.println("Workers have completed.  Total: " + num);
            }
        });

        OldStyleLambdaCallbackMain oldStyleLambdaCallbackMain = new OldStyleLambdaCallbackMain();
        oldStyleLambdaCallbackMain.start();
//
//        // same thing, but a little shorter in syntax
        oldStyleLambdaCallbackMain.startAsync(num -> {
            System.out.println("(LAMBDA) Workers have completed.  Total: " + num);
        });

        // Functional interfaces
        // These are seen in the form of lambdas everywhere

        /*
         * Consumer<T>	        accept(T)	    takes input, returns nothing
         * Function<T, R>	    apply(T)	    takes input, returns output
         * Supplier<T>	        get()	        no input, returns output
         * Runnable	            run()	        no input, no output
         * BiConsumer<T, U>	    accept(T, U)	two inputs
         * BiFunction<T, U, R>	apply(T, U)	    two inputs → result
         *
         */

        // This time, we will use a BiConsumer and combine the results here instead
        // This is the accept(T, U) method, but in lambda form
        OldStyleCallbackMain callbackUsingFunctionalInterface = new OldStyleCallbackMain();
        // same as using startAsync(new BiConsumer<Integer, Integer> {
        //      @override
        //      accept(one, two) {
        //          // do something
        //      }
        // });
        callbackUsingFunctionalInterface.startAsync((num1, num2) -> {
            System.out.println("Results finished.  Combining for total...");
            int total = num1 + num2;
            System.out.println("BiConsumer total: " + total);
        });
        FuturesMain futuresMain = new FuturesMain();
        futuresMain.startFutureDemo();

        futuresMain.startCompletableFutureDemo();
        System.out.println("Calling shutdown for executors.");
        futuresMain.shutdown();
    }

}