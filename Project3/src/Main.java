import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// instanciar um objeto da classe Scanner
		
		
		Scanner Abroba;
		Abroba = new Scanner(System.in);
		
		
		int num1, num2;
		
		
		System.out.println("Digite um numero! ");
		num1 = Abroba.nextInt();
		System.out.println("Digite outro numero! ");
		num2 = Abroba.nextInt();
		System.out.println("Seu numero é: " + num1);
		System.out.println("E tambem o: " + num2);
		System.out.println("A soma deles é: " + (num2 + num1));
		
		
		Abroba.close();
		
	}

}
