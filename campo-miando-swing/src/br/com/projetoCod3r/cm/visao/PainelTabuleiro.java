package br.com.projetoCod3r.cm.visao;

import java.awt.GridLayout;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import br.com.projetoCod3r.cm.modelo.Tabuleiro;

@SuppressWarnings("serial")
public class PainelTabuleiro extends JPanel {//agrupador de elementos visuais

	public PainelTabuleiro(Tabuleiro tabuleiro) {
		
		setLayout(new GridLayout(tabuleiro.getLinhas(), tabuleiro.getColunas()));
		
		tabuleiro.paraCadaCampo(c -> add(new BotaoCampo(c)));
		
		tabuleiro.registrarObservador(e ->{
				SwingUtilities.invokeLater(() -> {
					if(e.isGanhou()) {
						JOptionPane.showMessageDialog(this, "Jogo Finalizado com Sucesso!");
					}else {
						JOptionPane.showMessageDialog(this, "Você fracassou miseravelemente!");	
					}
					
					tabuleiro.reiniciar();
				});
		});
	
		
		
			
		
	}
}

