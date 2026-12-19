package src;

import java.util.function.Supplier;

public final class Lazy<T> implements Supplier<T> {
    private volatile Supplier<? extends T> supplier = null;
    private Object lock = new Object();
    private volatile T result = null;

    public Lazy(Supplier<? extends T> supplier) {
        this.supplier = supplier;
    }

    @Override
    public T get() {
        if (supplier != null) {
            synchronized (lock) {
                var localSupplier = supplier;
                if (localSupplier != null) {
                    result = localSupplier.get();
                    supplier = null;
                }
            }
        }

        return result;
    }
}
