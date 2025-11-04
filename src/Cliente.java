package parte1.CuentasBanco;

public class Cliente {
	
	//Declaracion de atributos
	
	private String nom;
	private String dni; // string porque el dni lleva letra
	private int telf;
	private String email;
	
	/**
	 * Contructor de mi clase Cliente 
	 * @param nom = un String con el nombre del Cliente
	 * @param dni = un String con el Dni del Cliente
	 * @param telf = un int con el telefono del cliente
	 * @param email = un String con el correo del cliente
	 */
	public Cliente (String nom, String dni, int telf, String email) {
		this.nom= nom;
		this.dni=dni;
		this.telf=telf;
		this.email=email; 
	}
	
	// Declaracion de metodos getter (consulta) y setter (modificacion)
	public String getNom() {
		return nom;
	}
	
	public void setNom(String nombre) { 
		this.nom = nombre;
	}
	
	public String getDni() {
		return dni;
	}
	
	public void setDni(String nuevoDni) {
		this.dni = nuevoDni;
	}
	
	public int getTelefono() {
		return telf;
	}
	
	public void setTelefono(int nuevoTelefono) {
		this.telf = nuevoTelefono;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String nuevoEmail) {
		this.email = nuevoEmail;
	}
	
	
	public String toString() {
		return "Nombre del cliente: " +this.getNom()+"\n"+
				"Dni del cliente: "+this.getDni()+"\n"+
				"Telefono del cliente: " +this.getTelefono()+"\n"+
				"Email del cliente: "+this.getEmail();
		       
	}

}
