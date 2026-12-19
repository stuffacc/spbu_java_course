package src;

import java.util.function.Supplier;

public final class Lazy<T> implements Supplier<T> {
    private Supplier<? extends T> supplier = null;
    private T result = null;

    public Lazy(Supplier<? extends T> supplier) {
        this.supplier = supplier;
    }

    @Override
    public T get() {
        if (supplier != null) {
            synchronized (this) {
                if (supplier != null) {
                    result = supplier.get();
                    System.out.println("get");
                    supplier = null;
                }
            }
        }

        return result;
    }
}
