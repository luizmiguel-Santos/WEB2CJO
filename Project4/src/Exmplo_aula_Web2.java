import java.util.Random;
import javax.swing.JOptionPane;

public class Exmplo_aula_Web2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random geradordenumero = new Random();
		
		int num_dado1, num_dado2, soma, tentativas, opcao, aposta;
		boolean acertou;
		
		do {
			
			num_dado1 = geradordenumero.nextInt(6) + 1;
			num_dado2 = geradordenumero.nextInt(6) + 1;
			soma = num_dado1 + num_dado2;
			tentativas = 3;
			System.out.println("Face 1: " + num_dado1 + " - face 2: " + num_dado2 + " - Soma: " + soma);
			acertou = false;
			while(!acertou && tentativas > 0) {
				tentativas--;
				aposta = Integer.parseInt(JOptionPane.showInputDialog("Faca sua Bet: "));
				if(aposta == soma) {
					acertou = true;
				}else {
					JOptionPane.showMessageDialog(null, "Sua mae deve ter vergonha de voce.");
				}
			};
			if(acertou) {
				JOptionPane.showMessageDialog(null, "Fez o minimo, animal.");
			}else {
				JOptionPane.showMessageDialog(null, "Perdeu, burro.");
			}
			opcao = JOptionPane.showConfirmDialog(null, "Quer tentar denovo?");
			
		} while(opcao == 0);
			
		
		
		
		
	}

}
