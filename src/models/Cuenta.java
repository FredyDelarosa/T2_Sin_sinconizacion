package models;

public class Cuenta {
    private int saldo;

    public Cuenta(int saldo) {
        this.saldo = saldo;
    }

    public void depositar(int cantidad) {
        int nuevoSaldo = saldo + cantidad;

        saldo = nuevoSaldo;
    }

    public int getSaldo(){
        return saldo;
    }
}
