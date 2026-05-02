package unlar.edu.ar.service;


import unlar.edu.ar.model.CuentaBancaria;
import unlar.edu.ar.model.TipoTransaccion;
import unlar.edu.ar.exception.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CajeroService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void depositar(CuentaBancaria cuenta, double monto) {
        if (monto > 0) {
            cuenta.setSaldo(cuenta.getSaldo() + monto);
            registrar(cuenta, TipoTransaccion.DEPOSITO, monto);
        }
    }

    public void extraer(CuentaBancaria cuenta, double monto) 
            throws SaldoInsuficienteException, LimiteExtraccionExcedidoException, CuentaInactivaException {
        
        if (!cuenta.isActiva()) throw new CuentaInactivaException("La cuenta está inactiva.");
        if (monto > 10000) throw new LimiteExtraccionExcedidoException("El monto excede el límite de extracción.");
        if (monto > cuenta.getSaldo()) throw new SaldoInsuficienteException("No posee fondos suficientes.");

        cuenta.setSaldo(cuenta.getSaldo() - monto);
        registrar(cuenta, TipoTransaccion.EXTRACCION, monto);
    }

    private void registrar(CuentaBancaria cuenta, TipoTransaccion tipo, double monto) {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(LocalDateTime.now().format(formatter)).append("] ")
          .append(tipo).append(": $").append(String.format("%.2f", monto))
          .append(" | Saldo: $").append(String.format("%.2f", cuenta.getSaldo()));
        
        cuenta.getHistorialTransacciones().add(sb.toString());
    }
}