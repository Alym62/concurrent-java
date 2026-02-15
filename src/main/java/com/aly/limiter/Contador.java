package com.aly.limiter;

public class Contador {
    private int count;

    public Contador() {
        this.count = 0;
    }

    public synchronized void incrementar() {
        this.count++;
    }

    public synchronized int getCount() {
        return this.count;
    }
}
