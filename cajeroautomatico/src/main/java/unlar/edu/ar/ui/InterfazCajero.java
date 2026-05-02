package unlar.edu.ar.ui;

import unlar.edu.ar.model.CuentaBancaria;
import unlar.edu.ar.service.CajeroService;
import unlar.edu.ar.exception.*;
import unlar.edu.ar.util.FormatUtil;
import java.util.Scanner;
import java.util.InputMismatchException;


public class InterfazCajero {
    private CajeroService service= new CajeroService();
    private Scanner scanner = new Scanner(System.in);

    public void iniciarMenu(CuentaBancaria cuenta) {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- Menú del Cajero-UNLAR ---");
            System.err.println("Titular: " + cuenta.getTitular());
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Extraer");
            System.out.println("4. Ver Historial de Transacciones");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                switch (opcion) {
                    case 1 -> System.out.println("\nSaldo actual: $" + FormatUtil.formatearMoneda(cuenta.getSaldo()));
                    case 2 -> {
                        System.out.print("\nIngrese el monto a depositar: ");
                        double montoDeposito = scanner.nextDouble();
                        service.depositar(cuenta, montoDeposito);
                        System.out.println("\nDepósito exitoso. Nuevo saldo: $" + FormatUtil.formatearMoneda(cuenta.getSaldo()));
                    }

                    case 3 -> {
                        System.out.print("\nIngrese el monto a extraer: ");
                        double montoExtraccion = scanner.nextDouble();
                        service.extraer(cuenta, montoExtraccion);
                        System.out.println("\nExtracción exitosa. Nuevo saldo: $" + FormatUtil.formatearMoneda(cuenta.getSaldo()));
                    }
                    case 4 -> {
                        System.out.println("\nHistorial de Transacciones:");
                        var historial = cuenta.getHistorialTransacciones();
                        int inicio = Math.max(0, historial.size() - 10);
                        for (int i = inicio; i < historial.size(); i++) {
                            System.out.println(historial.get(i));
                        }
                    }
                    case 5 -> salir = true;
                    default -> System.out.println("\nOpción no válida. Intente nuevamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nEntrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer
            } catch (SaldoInsuficienteException | LimiteExtraccionExcedidoException | CuentaInactivaException e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }
}    
                       