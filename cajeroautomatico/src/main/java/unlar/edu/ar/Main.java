package unlar.edu.ar;
import unlar.edu.ar.model.CuentaBancaria;
import unlar.edu.ar.ui.InterfazCajero;
import unlar.edu.ar.service.CajeroService;
import unlar.edu.ar.exception.*;

public class Main {
    public static void main(String[] args) {
        CajeroService cajeroService = new CajeroService();
        
        CuentaBancaria cuenta1 = new CuentaBancaria("123456789", "Juan Perez", 1000.00);
        CuentaBancaria cuenta2 = new CuentaBancaria("987654321", "Maria Lopez", 500.00);
        CuentaBancaria cuenta3 = new CuentaBancaria("555555555", "Carlos Gomez", 2000.00);

        System.out.println("Simulacion de 15 transacciones:");
        try {
            cajeroService.depositar(cuenta1, 100.00);
            cajeroService.extraer(cuenta1, 150.00);
            cajeroService.extraer(cuenta1, 1200.00); 
            cajeroService.depositar(cuenta1,3000.00);
            cajeroService.extraer(cuenta1, 500.00);
            
            System.out.println("Cuenta 1 - 5 transacciones completadas.");
        } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
            System.out.println("Error en cuenta 1: " + e.getMessage());
        }

        try {
            cajeroService.extraer(cuenta2, 11000.00);
            cajeroService.depositar(cuenta2, 300.00);
        } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
            System.out.println("Excepcion capturada (Limite): " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Excepcion en cuenta 2: " + e.getMessage());
        }

        try {
            cajeroService.depositar(cuenta2, 200.00);
            cajeroService.extraer(cuenta2, 100.00);
            cajeroService.extraer(cuenta2, 700.00);
            System.out.println("Cuenta 2 - 5 transacciones completadas.");
        } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
            System.out.println("Error en cuenta 2: " + e.getMessage());
        }

        try {
            cajeroService.extraer (cuenta3, 2500.00);
        } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
            System.out.println("Excepcion capturada (Saldo): " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Excepcion en cuenta 3: " + e.getMessage());
        }

        try {
            cajeroService.depositar(cuenta3, 500.00);
            cajeroService.extraer(cuenta3, 1000.00);
            cajeroService.depositar(cuenta3, 300.00);
            cajeroService.extraer(cuenta3, 1500.00);
            System.out.println("Cuenta 3 - 5 transacciones completadas.");
        } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
            System.out.println("Error en cuenta 3: " + e.getMessage());
        }
        System.out.println("\nSimulacion completada.");

        InterfazCajero interfaz = new InterfazCajero();
        interfaz.iniciarMenu(cuenta1);
    }
}
