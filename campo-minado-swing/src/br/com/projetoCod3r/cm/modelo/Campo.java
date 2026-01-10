package br.com.projetoCod3r.cm.modelo;

import java.util.ArrayList;
import java.util.List;

public class Campo{
	
	private final int linha;
	private final int coluna;
	
	private boolean minado = false;
	private boolean marcado = false;
	private boolean aberto = false ;// de natureza é true
	
	private List<Campo> vizinhos = new ArrayList<>();
	private List<CampoObservador> observadores= new ArrayList<>();	
	
	Campo (int linha, int coluna){
		this.linha = linha;
		this.coluna = coluna;	
	}
	
	public void registrarObservador(CampoObservador observador) {
		observadores.add(observador);//cadastrando na lista
	}
	
	private void notificarObservadores(CampoEvento evento) {//chamada interna
		observadores.stream().forEach(o -> o.eventoOcorreu(this, evento));
	}
	
	boolean adiconarVizinho(Campo Vizinho) {
		boolean linhaDiferente = linha != Vizinho.linha;
		boolean colunaDiferente = coluna != Vizinho.coluna;
		boolean diagonal = linhaDiferente && colunaDiferente;
		
		int deltaLinha = Math.abs(linha - Vizinho.linha);
		int deltaColuna = Math.abs(coluna - Vizinho.coluna);
		int deltaGeral = deltaLinha + deltaColuna;
		
		if(deltaGeral == 1 && !diagonal) {
			vizinhos.add(Vizinho);
			return true;
		}else if(deltaGeral == 2 && diagonal) {
			vizinhos.add(Vizinho);			
			return true;
		}else {
			return false;
		}
	}
	
	 public void alternarMarcado() {//Usado para quando for realizar um click no campo
		if(!aberto) {
			marcado = !marcado;
			if(marcado) {
				notificarObservadores(CampoEvento.MARCAR);//notifica todos observadores
			}else {
				notificarObservadores(CampoEvento.DESMARCAR);//notifica todos observadores
			}
		}
	}
	/**
	 * @param  Caso esteja minado, o jogo chegará ao fim
	 * @return
	 * @throws ExplosaoException para 'minado'
	 * 
	 * */
	 public boolean abrir(){
		if(!marcado == !aberto) {			
			if(minado) {
				notificarObservadores(CampoEvento.EXPLODIR);
				return true;//O campo esta aberto assim trava com runtine
			}
			setAberto(true);
			if(vizinhancaSegura()){
				vizinhos.forEach(v -> v.abrir());
			}
			 return true;
		}else {
		    return false;
		}
	}

	 public boolean vizinhancaSegura() {//vizinhança segura
		return vizinhos.stream().noneMatch( s -> s.minado);
	}
	
	void minar() {
		minado = true;
	}
	
	public boolean isMinado() {
		return minado;
	}
	
	public boolean isMarcado(){
		return marcado;
	}

	void setAberto(boolean aberto) {
		this.aberto = aberto;
		
		if(aberto) {
			notificarObservadores(CampoEvento.ABRIR);
		}
	}

	public boolean isAberto(){
		return aberto;
	}
	
	public boolean isFechado(){
		return !isAberto();
	}

	public int getLinha() {
		return linha;
	}

	public int getColuna() {
		return coluna;
	}

	boolean objetivoAlcancado(){
		boolean desvendado = !minado && aberto;
		boolean protegido = !minado && marcado;
		return desvendado || protegido;
	}
	
	 public int minasNaVizinhanca(){
		return (int) vizinhos.stream().filter(v -> v.minado).count();
	}
	
	void reiniciar() {
		aberto = false;
		minado = false;
		marcado = false;
		notificarObservadores(CampoEvento.REINICIAR);
	}
	
		
}
