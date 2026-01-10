package br.com.projetoCod3r.cm.modelo;

public class ResultadoEvento {
	
	@SuppressWarnings("unused")
	private final boolean ganhou;

	public ResultadoEvento(boolean ganhou) {
		this.ganhou = ganhou;
	}
	
	public boolean isGanhou() {
		return ganhou;
	}
	
}
