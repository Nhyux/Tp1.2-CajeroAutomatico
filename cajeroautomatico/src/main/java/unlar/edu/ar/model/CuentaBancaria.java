package unlar.edu.ar.model;
import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
    private final String numeroCuenta;
    private String titular; 
    private double saldo; 
    private boolean activa; 
    private List<String> historialTransacciones;

    public CuentaBancaria (String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.activa = true;
        this.historialTransacciones = new ArrayList<>();
    }

    public String getNumeroCuenta() {return numeroCuenta;  } 
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public boolean isActiva() { return activa; }
    public List<String> getHistorialTransacciones() { return historialTransacciones; }

    public void setSaldo(double saldo) { this.saldo = saldo; }
    public void setActiva(boolean activa) { this.activa = activa; }
}