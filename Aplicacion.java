import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
        
        //instancias de la clase persona
        Persona p1 = new Persona("Camila Morales", 26);
        Persona p2 = new Persona("Bastian Muñoz", 25);
        Persona p3 = new Persona("Catalina Valenzuela", 27);

        //instancia de cuentas bancarias
        CuentaBancaria cuenta1 = new CuentaBancaria(70000, p1);
        CuentaBancaria cuenta2 = new CuentaBancaria(86000, p2);
        CuentaBancaria cuenta3 = new CuentaBancaria(100000, p3);

        //operaciones bancarias
        cuenta1.depositar(45000);
        System.out.println(cuenta1.getSaldo());
        cuenta1.retirar(5000);
        System.out.println(cuenta1.getSaldo());

        cuenta2.depositar(30800);
        System.out.println(cuenta2.getSaldo());
        cuenta2.retirar(126000); //fondos insuficientes
        System.out.println(cuenta2.getSaldo());

        cuenta3.depositar(10790);
        System.out.println(cuenta3.getSaldo());
        cuenta3.depositar(3700);
        System.out.println(cuenta3.getSaldo());

        System.out.println("Camila, tu saldo es de: " + cuenta1.getSaldo());
        System.out.println("Bastian, tu saldo es de: " + cuenta2.getSaldo());
        System.out.println("Catalina, tu saldo es de: " + cuenta3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
