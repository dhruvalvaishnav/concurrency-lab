```java
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public class ThreadPoolCustom {

    public ThreadPoolCustom(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit) { }

    public void execute(Runnable command) { }

    public <T> java.util.concurrent.Future<T> submit(Callable<T> task) { return null; }

    public <T> java.util.concurrent.Future<T> submit(Runnable task, T result) { return null; }

    public java.util.concurrent.Future<?> submit(Runnable task) { return null; }

    public void shutdown() { }

    public java.util.List<Runnable> shutdownNow() { return null; }

    public boolean isShutdown() { return false; }

    public boolean isTerminated() { return false; }

    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException { return false; }

    public int getPoolSize() { return 0; }

    public int getActiveCount() { return 0; }

    public int getQueueSize() { return 0; }
}
```