package org.tft.core.model.stat;

public class ModifiableStat<T> {
    private final T base;
    private T current;

    public ModifiableStat(T base, T current) {
        this.base = base;
        this.current = current;
    }

    public ModifiableStat(T initialStat) {
        this.base = initialStat;
        this.current = initialStat;
    }

    public T getBase() {
        return base;
    }

    public T getCurrent() {
        return current;
    }

    public void setCurrent(T current) {
        this.current = current;
    }

}
