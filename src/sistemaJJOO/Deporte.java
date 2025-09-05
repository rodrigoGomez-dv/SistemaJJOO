package sistemaJJOO;

public class Deporte {
	private String nombre;
	private String tipo;
	
	public Deporte(String nombre, String tipo) {
		super();
		this.nombre = nombre;
		this.tipo = tipo;
	}
	public String getNombre() {
		return nombre;
	}
	public String getTipo() {
		return tipo;
	}

	@Override
	public String toString() {
		return "Deporte [nombre=" + nombre + ", tipo=" + tipo + "]";
	}
	
}
