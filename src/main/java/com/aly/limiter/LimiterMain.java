package com.aly.limiter;

public class LimiterMain {
    public static void main(String[] args) {
        final Contador contador1 = new Contador();

        final Thread thread1 = new Thread(() -> {
            ContadorService.chamarServicoExterno(contador1);
        }, "contador-1");
        final Thread thread2 = new Thread(() -> {
            ContadorService.chamarServicoExterno(contador1);
        }, "contador-2");
        final Thread thread3 = new Thread(() -> {
            ContadorService.chamarServicoExterno(contador1);
        }, "contador-3");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
