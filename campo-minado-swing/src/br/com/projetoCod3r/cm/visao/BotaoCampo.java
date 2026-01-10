package br.com.projetoCod3r.cm.visao;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;

import br.com.projetoCod3r.cm.modelo.Campo;
import br.com.projetoCod3r.cm.modelo.CampoEvento;
import br.com.projetoCod3r.cm.modelo.CampoObservador;

@SuppressWarnings("serial")
public class BotaoCampo extends JButton implements CampoObservador, MouseListener{//Para click
	
	private final Color BG_PADRAO = Color.decode("#2E8B57");
	private final Color BG_MARCAR = new Color(8, 179, 247);
	private final Color BG_EXPLODIR= new Color(189, 66, 68);
	private final Color TEXTO_VERDE= new Color(0, 100, 0);
	
	
	private  Campo campo;
	
	public BotaoCampo(Campo campo) {
		this.campo = campo;
		setBackground(BG_PADRAO);
		setBorder(BorderFactory.createBevelBorder(0));
		
		addMouseListener(this);
		campo.registrarObservador(this);
		
	}
	@Override
	public void eventoOcorreu(Campo campo, CampoEvento evento) {
		switch(evento) {
		case ABRIR:
			aplicarEstiloAbrir();
			break;
		case MARCAR:
			aplicarEstiloMarcar();
			break;
		case EXPLODIR:
			aplicarEstiloExplodir();
			break;
		default:
			aplicarEstiloPadrao();
			break;
		}
		
	}
	
	private void aplicarEstiloPadrao() {
		setBackground(BG_PADRAO);
		setText("");
		setBorder(BorderFactory.createBevelBorder(0));
		
	}
	private void aplicarEstiloExplodir() {
		setBackground(Color.decode("#556B2F"));
		setForeground(Color.BLACK);
		setText("@");		
	}
	private void aplicarEstiloMarcar() {
		setBackground(BG_MARCAR);
		setText("M");
	}
	private void aplicarEstiloAbrir() {
		setBorder(BorderFactory.createLineBorder(Color.gray));
		
		if(campo.isMinado()) {
			setBackground(BG_EXPLODIR);
			return;
		}
		
		setBackground(Color.WHITE);
		
		switch (campo.minasNaVizinhanca()) {
		case 1: 
			setForeground(TEXTO_VERDE);
			break;
		case 2:
			setForeground(Color.BLUE);
			break;
		case 3: 
			setForeground(Color.BLACK);
			break;
		case 4:
		case 5:
			setForeground(Color.RED);
			break;
		default:
			setForeground(Color.PINK);
		}
		String valor = !campo.vizinhancaSegura() ? campo.minasNaVizinhanca() + "" : "";		
		setText(valor);
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		
	}
	
	@Override
	public void mousePressed(MouseEvent e) {
		if(e.getButton() == 1) {
			campo.abrir();
			}else {
			campo.alternarMarcado();
		}
		
	}
	
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}

