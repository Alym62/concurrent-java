package com.aly.limiter;

import java.util.concurrent.Semaphore;

public class ContadorService {
    private static final Semaphore semaphore = new Semaphore(2);

    public static void chamarServicoExterno(Contador contador) {
        try {
            semaphore.acquire();

            /**
             * Simula chamadas a serviços externos
             */
            sleep();

            contador.incrementar();
            System.out.println(contador.getCount());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaphore.release();
        }
    }

    private static void sleep() {
        try {
            Thread.sleep(1000);
            System.out.println(Thread.currentThread().getName() + " chamou o serviço");
        } catch (InterruptedException exception) {
            throw new RuntimeException(exception);
        }
    }
}
