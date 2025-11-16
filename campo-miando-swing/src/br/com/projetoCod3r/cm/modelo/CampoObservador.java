package br.com.projetoCod3r.cm.modelo;

@FunctionalInterface
public abstract interface CampoObservador {

	public void eventoOcorreu(Campo campo, CampoEvento evento);
}
