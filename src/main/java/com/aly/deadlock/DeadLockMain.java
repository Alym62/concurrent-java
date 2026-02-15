package com.aly.deadlock;

public class DeadLockMain {
    public static void main(String[] args) {
        final Conta conta1 = new Conta(4040);
        conta1.setSaldo(2000.0);
        final Conta conta2 = new Conta(4043);
        conta2.setSaldo(2000.0);

        Thread thread1 = new Thread(() -> {
            TransferenciaService.transferirSeguro(conta1, conta2, 100);
        }, "Conta-1");
        Thread thread2 = new Thread(() -> {
            TransferenciaService.transferirSeguro(conta2, conta1, 100);
        }, "Conta-2");

        thread1.start();
        thread2.start();
    }
}
