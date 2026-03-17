import javax.swing.JOptionPane;

public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1, num2, soma;
		
		 num1 = Integer.parseInt(JOptionPane.showInputDialog("Diga-me seu numero imediatamente: "));
		 num2 = Integer.parseInt(JOptionPane.showInputDialog("Diga-me mais um numero imediatamente: "));
		 
		 soma = num1 + num2;
		 
		 JOptionPane.showMessageDialog(null, "Seus numeros foram: " + num1);
		 JOptionPane.showMessageDialog(null," E: " + num2 + " Correto?");
		 JOptionPane.showMessageDialog(null, "A soma deu: " + soma);
		
	}

}
