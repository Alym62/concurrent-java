package com.aly.deadlock;

public class Conta {
    private int numConta;
    private double saldo;

    public Conta() {}

    public Conta(int numConta) {
        this.numConta = numConta;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void creditar(double valor) {
        this.saldo += valor;
        System.out.println("Transferência recebida com o valor R$ " + valor + " Saldo atual: " + this.saldo);
    }

    public void debitar(double valor) {
        if (this.saldo < 0.0 || valor > this.saldo) {
            throw new IllegalArgumentException("Não é possível realizar um saque pois sua conta está negativa: " + this.saldo);
        }

        this.saldo -= valor;
        System.out.println("Valor debitado com sucesso. Saldo atual: " + this.saldo);
    }

    @Override
    public String toString() {
        return "Conta{" +
                "numConta=" + numConta +
                ", saldo=" + saldo +
                '}';
    }
}
