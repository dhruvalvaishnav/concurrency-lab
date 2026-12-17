```java
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class CompletableFuturePipeline<T, R> {

    private final List<Function<?, ?>> stages = new ArrayList<>();

    public <S> CompletableFuturePipeline<T, S> addStage(Function<? super T, ? extends S> stage) {
        stages.add(stage);
        return (CompletableFuturePipeline<T, S>) this;
    }

    public CompletableFuture<R> execute(T input) {
        CompletableFuture<Object> future = CompletableFuture.completedFuture(input);
        for (Function<?, ?> stage : stages) {
            future = future.thenApply((Function<Object, Object>) stage);
        }
        return (CompletableFuture<R>) future;
    }

    public static <T> CompletableFuturePipeline<T, T> create() {
        return new CompletableFuturePipeline<>();
    }
}
```