package sistemaJJOO;

import java.util.ArrayList;
import java.util.List;
public class Boxeo extends Deporte{
	private List<String> categoria;
	private int cantRounds;
	private List<String> cinturonesOficiales;
	public Boxeo(String nombre, String tipo, String categoria, int cantRounds, String cinturonesOficiales) {
		super(nombre, tipo);
		this.categoria = new ArrayList<>();
		this.cantRounds = cantRounds;
		this.cinturonesOficiales = new ArrayList<>();
	}
	public List<String> getCategoria() {
		return categoria;
	}
	public int getCantRounds() {
		return cantRounds;
	}
	public void setCantRounds(int cantRounds) {
		this.cantRounds = cantRounds;
	}
	public List<String> getCinturonesOficiales() {
		return cinturonesOficiales;
	}
	public void setCinturonesOficiales(List<String> cinturonesOficiales) {
		this.cinturonesOficiales = cinturonesOficiales;
	}
	@Override
	public String toString() {
		return "Boxeo [categorias: " + categoria + "\nCantidad de Rounds de pelea por campeonato mundial: " + cantRounds +
				"\nCinturones Oficiales: " + cinturonesOficiales + "]";
	}
	
}