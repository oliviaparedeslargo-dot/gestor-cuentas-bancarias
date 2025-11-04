package parte1.CuentasBanco;

import Utilidades.IO;

public class CuentaBancaria {

	// Declaracion de atributos
	private Cliente titular;
	private String numCuenta;
	private double saldo;
	private double limiteDescubierto;

	// Constructor
	public CuentaBancaria(Cliente titular, String numCuenta, double saldo, double limiteDescubierto) {
		this.titular = titular;
		this.numCuenta = numCuenta;
		this.saldo = saldo;
		this.limiteDescubierto = limiteDescubierto;
		if (limiteDescubierto >= 0) {
			this.limiteDescubierto = limiteDescubierto;
		} else {
			this.limiteDescubierto = 0;
			IO.mostrarMensaje("Error. El limite de descubierto no puede ser negativo.");
		}
	}

	// Declaracion de metodos getter y setter
	public Cliente getTitular() {
		return titular;
	}

	public void setTitular(Cliente titular) {
		this.titular = titular;
	}

	public String getNumCuenta() {
		return numCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	private void setSaldo(double saldo) { 
		this.saldo = saldo;
	}

	public double getLimiteDescubierto() {
		return limiteDescubierto;
	}

	public void setLimiteDescubierto(double limiteDescubierto) {
		if (limiteDescubierto >= 0) {
			this.limiteDescubierto = limiteDescubierto;
		} else {
			IO.mostrarMensaje("Error. El limite descubierto no puede ser negativo.");
		}
	}

	// Metodos para depositar, retirar y transferir

	public boolean depositar(double cantidad) {
		if (cantidad > 0) {
			this.saldo += cantidad;
			return true;
		} else 
			return false;
	}

	public boolean retirar(double cantidad) {
		if (cantidad <= 0) {
			return false;
		} else {
		}
		if ((this.saldo - cantidad) >= -this.limiteDescubierto) {
			this.saldo -= cantidad;
			return true;
		} else {
			return false;
		}
	}

	public boolean transferir(CuentaBancaria cuentaDestino, double cantidad) {
		if (cuentaDestino == null) {
			return false;
		}
		if (this.numCuenta.equals(cuentaDestino.getNumCuenta())) {
			return false;
		}
		boolean retiroExitoso = this.retirar(cantidad);
		if (retiroExitoso) {
			cuentaDestino.depositar(cantidad);
			return true;
		} else {
			return false;
		}
	}

	public void mostrarInformacion() {
		IO.mostrarMensaje("---- Informacion de la cuenta bancaria ----");
		IO.mostrarMensaje("Numero de la cuenta: " + this.numCuenta);
		IO.mostrarMensaje("Saldo actual: " + this.saldo);
		IO.mostrarMensaje("Limite descubierto: " + this.limiteDescubierto);
		IO.mostrarMensaje("TItular: \n" + this.titular.toString());
	}
}
