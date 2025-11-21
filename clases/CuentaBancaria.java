package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private int numeroCuenta;
    private Persona titular;

    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

    //para generar número de 6 dígitos de forma aleatoria
    private int generarNumeroCuenta(){
        Random numeroAleatorio = new Random();
        int numeroCuenta = 100000 + numeroAleatorio.nextInt(900000);
        return numeroCuenta;
    }

    //getters y setters

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    //metodo deposito
    public void depositar(double monto){
        saldo += monto;
    }

    //metodo retiro
    public void retirar(double monto){
        if(monto > 0 && monto <= saldo){
            saldo -= monto;
        }else if(monto > saldo) {
            System.out.println("Fondos insuficientes");
        }else{
            System.out.println("Error");
        }
    }

    //desplegar informacion
    public void despliegaInformacion(){
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
        System.out.println("Titular:");
        titular.despliegaInformacion();
    }

    //mostrar información de todas las cuentas bancarias
    public static void imprimeInformacionDeTodasLasCuentas(){
    for (CuentaBancaria cuenta : listaDeCuentasBancarias){
        cuenta.despliegaInformacion();
    }
}
}
