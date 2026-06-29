import java.util.concurrent.CompletableFuture;

public class CompletbleFuture {
    public static void main(String[] args) {


        CompletableFuture<Integer>completableFuture=CompletableFuture
                .supplyAsync(
                        () -> 5
                ).thenApply(
                        x->x * 10
                ).thenApply(
                        x->x + 20
                );
        System.out.println(completableFuture.join());

    }
}
