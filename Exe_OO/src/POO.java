
public class POO {

		// TODO Auto-generated method stub
		
		// declaracao de atributos
		
		private int id;
		private String clientname;
		private double balance;
		
		// construtor da classe com argumentos
		
		public POO(int id, String clientname, double balance) {
			this.id = id;
			this.clientname = clientname;
			this.balance = balance;
		}
		
		// construtor padrão
		
		public POO() {
			
		}
		
		public int getId() {
			return id;
		}
		
		public void setId(int id) {
			this.id = id;
		}
		
		public void withdraw (double amount){
			if (amount <= balance) {
				balance -= amount;
			}
		}
		
		public void deposit (double amount) {
			if (amount > 0) {
				balance += amount;
			}
		}
		
		public void displayDetails () {
			System.out.println("Dados da conta: ");
			System.out.println("Codigo: " + id);
			System.out.println("Nome do cliente: " + clientname);
			System.out.println("Saldo: R$  " + balance);
		}
}


