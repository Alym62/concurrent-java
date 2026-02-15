package com.aly.deadlock;

public class TransferenciaService {
    public static void transferir(Conta origem, Conta destino, double valor) {
        synchronized (origem) {
            System.out.println(Thread.currentThread().getName() + "Lock na conta origem " + origem.getNumConta());

            /**
             * Simula uma chamada em uma API Externa ou algum tipo de validação.
             */
            sleep();

            synchronized (destino) {
                System.out.println(Thread.currentThread().getName() + "Lock na conta destino " + destino.getNumConta());

                origem.debitar(valor);
                destino.creditar(valor);
            }
        }
    }

    /**
     * Transferência segura sem deadLock
     */
    public static void transferirSeguro(Conta origem, Conta destino, double valor) {
        Conta primeiraContaParaProcessar = origem.getNumConta() < destino.getNumConta() ? origem : destino;
        Conta segundaContaParaProcessar = origem.getNumConta() < destino.getNumConta() ? destino : origem;

        synchronized (primeiraContaParaProcessar) {
            System.out.println(Thread.currentThread().getName() + "Lock na conta origem " + primeiraContaParaProcessar.getNumConta());

            /**
             * Simula uma chamada em uma API Externa ou algum tipo de validação.
             */
            sleep();

            synchronized (segundaContaParaProcessar) {
                System.out.println(Thread.currentThread().getName() + "Lock na conta destino " + segundaContaParaProcessar.getNumConta());

                origem.debitar(valor);
                destino.creditar(valor);
            }
        }
    }

    private static void sleep() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException exception) {
            throw new RuntimeException(exception);
        }
    }
}
