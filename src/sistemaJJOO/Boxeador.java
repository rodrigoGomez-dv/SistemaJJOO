package sistemaJJOO;

public class Boxeador{
	private String nombre;
	private String apellido;
	private int edad;
	private double peso;
	private Historial record;
	private Boxeo boxeo;
	
	public Boxeador(String nombre, String apellido, int edad, double peso, Historial record, Boxeo boxeo) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.peso = peso;
		this.record = record;
		this.boxeo = boxeo;	
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public Historial getRecord() {
		return record;
	}

	public void setRecord(Historial record) {
		this.record = record;
	}

	public Boxeo getBoxeo() {
		return boxeo;
	}

	public void setBoxeo(Boxeo boxeo) {
		this.boxeo = boxeo;
	}
	public String obtenerCategoriaSegunPeso(){
		if (peso <= 50.8){
			return "Mosca";
		} else if (peso <= 52.1) {
			return "Super Mosca";
		}else if (peso <= 53.5) {
			return "Gallo";
		}else if (peso <= 55.3 ) {
			return "Super Gallo";
		}else if (peso <= 57.1) {
			return "Pluma";
		}else if (peso <= 58.9) {
			return "Super Pluma";
		}else if (peso <=61.2) {
			return "Ligero";
		}else if (peso <= 63.5) {
			return "Super Ligero";
		}else if (peso <= 66.6) {
			return "Welter";
		}else if (peso <= 69.8) {
			return "Super Welter";
		}else if (peso <= 72.5) {
			return "Mediano";
		}else if (peso <= 76.2) {
			return "Super Mediano";
		}else if (peso <= 79.3) {
			return "Semi Completo";
		}else if (peso <= 86.1) {
			return "Crucero";
		}else if (peso <= 90.7) {
			return "Bridger";
		}else if (peso >= 90.8) {
			return "Pesado";
		}else {
			return "Sin Categoria";
		}
	}
	@Override
	public String toString() {
		return "Boxeador [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", peso=" + peso
				+ ", record=" + record + ", boxeo=" + boxeo + "]";
	}
}