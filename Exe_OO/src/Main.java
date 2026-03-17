
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// instanciar um objeto da classe
		
		POO account1 = new POO(1, "cliente 1 ", 1000);
		System.out.println(account1);
		account1.displayDetails();
		account1.deposit(1000);
		System.out.println("Saldo atualizado: " + account1.balance + "0");
		account1.withdraw(1500);
		System.out.println("Saldo atualizado: " + account1.balance + "0");
		account1.clientname = "Kleber";
		account1.displayDetails();
		
		// instanciar outro objeto da classe POO
		
		POO account2 = new POO(2, "cliente 2 ", 2000);
		System.out.println(account2);
		account2.displayDetails();

	}

}
