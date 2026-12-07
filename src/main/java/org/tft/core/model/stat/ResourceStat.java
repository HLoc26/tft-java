package org.tft.core.model.stat;

public class ResourceStat {
    private int max;
    private int current;

    public ResourceStat(int max, int current) {
        this.max = Math.max(max, 0);
        this.current = Math.clamp(current, 0, this.max);
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = Math.max(max, 0);
        this.current = Math.min(this.current, this.max);
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = Math.clamp(current, 0, max);
    }

    public void modify(int delta) {
        this.current = Math.clamp(current + delta, 0, max);
    }

    public boolean isFull() {
        return current >= max;
    }

    public boolean isEmpty() {
        return current == 0;
    }
}
