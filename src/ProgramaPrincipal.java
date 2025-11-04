package parte1.CuentasBanco;

import Utilidades.IO;
import java.util.ArrayList;

public class ProgramaPrincipal {

	private static ArrayList<Cliente> listaCliente = new ArrayList<>();

	private static ArrayList<CuentaBancaria> listaCuentaBancaria = new ArrayList<>();

	private static int cuentaActivaIndex; // nos sirve de marcador para saber donde estamos

	public static void mostrarMenu() {
		CuentaBancaria cuentaActual = listaCuentaBancaria.get(cuentaActivaIndex);
		Cliente titularActual = cuentaActual.getTitular();
		IO.mostrarMensaje("\n=========================================");
		IO.mostrarMensaje("Bienvenido al sistema de gestion bancaria.");
		IO.mostrarMensaje("Cuenta activa: " + cuentaActual.getNumCuenta() + " | Titular " + titularActual.getNom());
		IO.mostrarMensaje("===========================================");
		IO.mostrarMensaje("Selecciona una opcion:");
		IO.mostrarMensaje("1. Depositar");
		IO.mostrarMensaje("2. Retirar");
		IO.mostrarMensaje("3. Transferir a otra cuenta");
		IO.mostrarMensaje("4. Mostrar informacion de la cuenta");
		IO.mostrarMensaje("5. Cambiar cuenta activa");
		IO.mostrarMensaje("0. Salir");
	}

	public static void iniciarDatos() {
		Cliente c1 = new Cliente("Olivia Paredes", "23547819G", 638958302, "olivia@gmail.com");
		listaCliente.add(c1);
		Cliente c2 = new Cliente("Taylor Swift", "67843528L", 789345298, "taylorswift@gmail.com");
		listaCliente.add(c2);
		Cliente c3 = new Cliente("Pedro Pascal", "34576528K", 689432190, "pedropascal@gmail.com");
		listaCliente.add(c3);
		Cliente c4 = new Cliente("Rosalia", "45283769D", 734198267, "rosalia@gmail.com");
		listaCliente.add(c4);
		Cliente c5 = new Cliente("Lara Raj", "67362149A", 623167343, "lararaj@gmail.com");
		listaCliente.add(c5);
		Cliente c6 = new Cliente("Evan Peters", "89870923S", 634453102, "evanpeters@gmail.com");
		listaCliente.add(c6);
		Cliente c7 = new Cliente("Robert Pattinson", "78900465H", 654234123, "robertpattinson@gmail.com");
		listaCliente.add(c7);
		Cliente c8 = new Cliente("Lady Gaga", "66666666D", 666666666, "ladygaga@gmail.com");
		listaCliente.add(c8);
		Cliente c9 = new Cliente("Sabrina Carpenter", "22564890S", 622867343, "sabrinacarpenter@gmail.com");
		listaCliente.add(c9);
		Cliente c10 = new Cliente("Lola Tung", "86900347P", 735290001, "lolatung@gmail.com");
		listaCliente.add(c10);

		CuentaBancaria cc1 = new CuentaBancaria(c1, "ES0000000001", 3000, 200);
		listaCuentaBancaria.add(cc1);
		CuentaBancaria cc2 = new CuentaBancaria(c2, "ES0000000002", 20000, 1000);
		listaCuentaBancaria.add(cc2);
		CuentaBancaria cc3 = new CuentaBancaria(c2, "ES0000000003", 1500, 100); // 2 Cuenta Titular: Taylor Swift
		listaCuentaBancaria.add(cc3);
		CuentaBancaria cc4 = new CuentaBancaria(c3, "ES0000000004", 500, 50);
		listaCuentaBancaria.add(cc4);
		CuentaBancaria cc5 = new CuentaBancaria(c4, "ES0000000005", 800, 0);
		listaCuentaBancaria.add(cc5);
		CuentaBancaria cc6 = new CuentaBancaria(c4, "ES0000000006", 1200, 300); // 2 Cuenta Titular: Rosalia
		listaCuentaBancaria.add(cc6);
		CuentaBancaria cc7 = new CuentaBancaria(c5, "ES0000000007", 5000, 500);
		listaCuentaBancaria.add(cc7);
		CuentaBancaria cc8 = new CuentaBancaria(c7, "ES0000000008", 100, 0);
		listaCuentaBancaria.add(cc8);
		CuentaBancaria cc9 = new CuentaBancaria(c8, "ES0000000009", 50, 50);
		listaCuentaBancaria.add(cc9);
		CuentaBancaria cc10 = new CuentaBancaria(c9, "ES0000000010", 750, 150);
		listaCuentaBancaria.add(cc10);
	}

	public static void depositarFondos(CuentaBancaria cuenta) {
		double cantidad = IO.pedirDouble("Ingresa cantidad a depositar: ");
		boolean exito = cuenta.depositar(cantidad);
		if (exito) {
			IO.mostrarMensaje("¡ Deposito exitoso! Saldo actual :" + cuenta.getSaldo());
		} else
			IO.mostrarMensaje("Error. El deposito debe ser una cantidad positiva.");
	}

	public static void retirarFondos(CuentaBancaria cuenta) {
		double cantidad = IO.pedirDouble("Ingresa cantidad a retirar: ");
		boolean exito = cuenta.retirar(cantidad);
		if (exito) {
			IO.mostrarMensaje("La retirada se ha efectuado con exito! Saldo actual: " + cuenta.getSaldo());
		} else {
			IO.mostrarMensaje("Saldo insuficiente y limite descubierto superado.");
		}
	}

	public static void transferirFondos(CuentaBancaria cuentaActiva, ArrayList<CuentaBancaria> totalCuentas) {
		IO.mostrarMensaje("Cuentas disponibles para tranferir:");
		ArrayList<CuentaBancaria> cuentasDisponibles = new ArrayList<>();
		for (CuentaBancaria cuenta : totalCuentas) {
			if (cuenta != cuentaActiva) {
				IO.mostrarMensaje(cuentasDisponibles.size() + "." + cuenta.getNumCuenta() + " - "
						+ cuenta.getTitular().getNom());
				cuentasDisponibles.add(cuenta);
			}
		}
		if (cuentasDisponibles.isEmpty()) {
			IO.mostrarMensaje("No hay cuentas disponibles para transferir.");
			return;
		}
		CuentaBancaria cuentaDestino = null;
		while (true) {
			int nuevaCuentaActivaIndex = IO.pedirEntero("Selecciona la cuenta destino:");
			if (nuevaCuentaActivaIndex >= 0 && nuevaCuentaActivaIndex < cuentasDisponibles.size()) {
				cuentaDestino = cuentasDisponibles.get(nuevaCuentaActivaIndex);
				break;
			} else
				IO.mostrarMensaje("Error. Índice no valido.");
		}
		double cantidad = IO.pedirDouble("Ingrese cantidad a transferir:");
		if (cantidad < 0) {
			IO.mostrarMensaje("Error. La cantidad debe ser ser positiva.");
			return;
		}
		boolean exito = cuentaActiva.transferir(cuentaDestino, cantidad);
		if (exito) {
			IO.mostrarMensaje("Transferencia realizada con exito! Saldo actual: " + cuentaActiva.getSaldo());
		} else
			IO.mostrarMensaje("Error. Saldo insuficiente.");

	}

	public static void mostrarInfo(CuentaBancaria cuenta) {
		cuenta.mostrarInformacion();
	}

	public static void cambiarCuenta() { 
		IO.mostrarMensaje("LISTADO DE TODAS LAS CUENTAS");
		for (int i = 0; i < listaCuentaBancaria.size(); i++) {
			CuentaBancaria cuenta = listaCuentaBancaria.get(i);
			String infoCuenta = (i +1)+ " " + cuenta.getNumCuenta() + " " + cuenta.getTitular().getNom();
			if (i == cuentaActivaIndex)  {
				infoCuenta += "  <-- (CUENTA ACTIVA)";
			}
			IO.mostrarMensaje(infoCuenta);
		}
			while (true) {
				int nuevoIndex = IO.pedirEntero("Selecciona la nueva cuenta:");
				int nuevoIndice = nuevoIndex- 1;
				if (nuevoIndice >=0 && nuevoIndice < listaCuentaBancaria.size()) {
					cuentaActivaIndex = nuevoIndice;
					IO.mostrarMensaje("Cuenta activa cambiada a: " +listaCuentaBancaria.get(cuentaActivaIndex).getNumCuenta());
					break;
				} else
					IO.mostrarMensaje("Error: Ese número no está en la lista.");
			}

		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		iniciarDatos();
		cuentaActivaIndex = 0;
		int opcion;

		do {
			CuentaBancaria cuentaActual = listaCuentaBancaria.get(cuentaActivaIndex);
			mostrarMenu();
			opcion = IO.pedirEntero("\nSelecciona una opcion: ");
			
			if (opcion == -1)
				continue;
			
			switch (opcion) {
			case 1: // Depositar
				depositarFondos(cuentaActual);
				break;
			case 2: // Retirar
				retirarFondos(cuentaActual);
				break;
			case 3: // Tranferir
				transferirFondos(cuentaActual, listaCuentaBancaria);
				break;
			case 4: // Mostrar la informacion de la cuenta bancaria activa.
				mostrarInfo(cuentaActual);
				break;
			case 5: // Cambiar de cuenta bancaria.
				cambiarCuenta();
				break;
			case 0: //Salir del menu
				IO.mostrarMensaje("Has salido del menu.");
				break;
			default:
				IO.mostrarMensaje("Error. Debes introducir un numero del 0-5");
			}

		} while (opcion != 0);

	}

}
